package com.it.exalt.belair.domain.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Places one order using token offers from multiple festival goers.
 * Offers are allocated in request order, and only the order's token cost is debited.
 */
public class PlaceGroupOrderUseCase {

    private final StockPort stockPort;
    private final OrderPort orderPort;
    private final ItemCatalogPort itemCatalogPort;
    private final TokenBalancePort tokenBalancePort;
    private final OrderReferenceGeneratorPort orderReferenceGeneratorPort;

    public PlaceGroupOrderUseCase(
            StockPort stockPort,
            OrderPort orderPort,
            ItemCatalogPort itemCatalogPort,
            TokenBalancePort tokenBalancePort,
            OrderReferenceGeneratorPort orderReferenceGeneratorPort
    ) {
        this.stockPort = stockPort;
        this.orderPort = orderPort;
        this.itemCatalogPort = itemCatalogPort;
        this.tokenBalancePort = tokenBalancePort;
        this.orderReferenceGeneratorPort = orderReferenceGeneratorPort;
    }

    /**
     * Creates an order when stock, pooled offers, and the allocated contributors' balances suffice.
     *
     * @param command requested items and maximum token contributions
     * @return the created group order with its actual contributions
     * @throws ItemOutOfStockException when any requested item cannot be reserved
     * @throws InsufficientGroupContributionsException when the offers do not cover the order cost
     * @throws InsufficientTokenBalanceException when a contributor cannot cover their allocated share
     */
    public Order execute(PlaceGroupOrderCommand command) {
        for (OrderItemCommand item : command.items()) {
            if (!stockPort.isAvailable(item.itemName(), item.quantity())) {
                throw new ItemOutOfStockException(item.itemName());
            }
        }

        List<String> itemNames = command.items().stream()
                .map(OrderItemCommand::itemName)
                .distinct()
                .toList();
        Map<String, CatalogItem> catalogItems = itemCatalogPort.findAllByNames(itemNames);
        List<OrderLine> orderLines = command.items().stream()
                .map(item -> createOrderLine(item, catalogItems))
                .toList();
        TokenCost totalCost = orderLines.stream()
                .map(OrderLine::totalCost)
                .reduce(new TokenCost(0, 0), TokenCost::add);
        List<OrderContribution> contributions = allocateContributions(command.contributions(), totalCost);

        for (OrderContribution contribution : contributions) {
            if (!tokenBalancePort.debitIfSufficient(
                    contribution.festivalGoerId(),
                    contribution.contributedTokens()
            )) {
                throw new InsufficientTokenBalanceException(contribution.festivalGoerId());
            }
        }

        for (OrderItemCommand item : command.items()) {
            if (!stockPort.deductIfAvailable(item.itemName(), item.quantity())) {
                throw new ItemOutOfStockException(item.itemName());
            }
        }

        String orderOwnerId = contributions.isEmpty()
                ? command.contributions().get(0).festivalGoerId()
                : contributions.get(0).festivalGoerId();
        Order order = new Order(
                orderReferenceGeneratorPort.generate(),
                orderOwnerId,
                orderLines,
                totalCost,
                OrderStatus.PENDING,
                contributions
        );
        orderPort.save(order);
        return order;
    }

    private List<OrderContribution> allocateContributions(
            List<GroupOrderContributionCommand> requestedContributions,
            TokenCost totalCost
    ) {
        TokenCost offeredTokens = requestedContributions.stream()
                .map(GroupOrderContributionCommand::offeredTokens)
                .reduce(new TokenCost(0, 0), TokenCost::add);
        if (offeredTokens.drinkTokens() < totalCost.drinkTokens()
                || offeredTokens.foodTokens() < totalCost.foodTokens()) {
            throw new InsufficientGroupContributionsException();
        }

        int remainingDrinkTokens = totalCost.drinkTokens();
        int remainingFoodTokens = totalCost.foodTokens();
        List<OrderContribution> contributions = new ArrayList<>();
        for (GroupOrderContributionCommand requestedContribution : requestedContributions) {
            int drinkTokens = Math.min(
                    requestedContribution.offeredTokens().drinkTokens(),
                    remainingDrinkTokens
            );
            int foodTokens = Math.min(
                    requestedContribution.offeredTokens().foodTokens(),
                    remainingFoodTokens
            );
            if (drinkTokens > 0 || foodTokens > 0) {
                contributions.add(new OrderContribution(
                        requestedContribution.festivalGoerId(),
                        new TokenCost(drinkTokens, foodTokens)
                ));
            }
            remainingDrinkTokens -= drinkTokens;
            remainingFoodTokens -= foodTokens;
        }
        return List.copyOf(contributions);
    }

    private OrderLine createOrderLine(
            OrderItemCommand item,
            Map<String, CatalogItem> catalogItems
    ) {
        CatalogItem catalogItem = catalogItems.get(item.itemName());
        if (catalogItem == null) {
            throw new IllegalStateException("Catalog response is missing item: " + item.itemName());
        }
        TokenCost itemCost = catalogItem.unitCost().multiply(item.quantity());
        return new OrderLine(item.itemName(), item.quantity(), itemCost);
    }
}
