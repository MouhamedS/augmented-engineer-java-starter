package com.it.exalt.belair.domain.order;

import java.util.List;
import java.util.Map;

public class PlaceOrderUseCase {

    private final StockPort stockPort;
    private final OrderPort orderPort;
    private final ItemCatalogPort itemCatalogPort;
    private final TokenBalancePort tokenBalancePort;
    private final OrderReferenceGeneratorPort orderReferenceGeneratorPort;

    public PlaceOrderUseCase(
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

    public Order execute(PlaceOrderCommand command) {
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

        OrderReference orderReference = orderReferenceGeneratorPort.generate();
        if (!tokenBalancePort.debitIfSufficient(command.festivalGoerId(), totalCost)) {
            throw new InsufficientTokenBalanceException(command.festivalGoerId());
        }

        for (OrderItemCommand item : command.items()) {
            if (!stockPort.deductIfAvailable(item.itemName(), item.quantity())) {
                throw new ItemOutOfStockException(item.itemName());
            }
        }

        Order order = new Order(
                orderReference,
                command.festivalGoerId(),
                orderLines,
                totalCost,
                OrderStatus.EN_ATTENTE
        );
        orderPort.save(order);
        return order;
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
