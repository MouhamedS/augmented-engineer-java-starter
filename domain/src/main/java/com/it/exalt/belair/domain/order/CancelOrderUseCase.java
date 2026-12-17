package com.it.exalt.belair.domain.order;

public class CancelOrderUseCase {

    private final OrderPort orderPort;
    private final TokenBalancePort tokenBalancePort;

    public CancelOrderUseCase(OrderPort orderPort, TokenBalancePort tokenBalancePort) {
        this.orderPort = orderPort;
        this.tokenBalancePort = tokenBalancePort;
    }

    public void execute(CancelOrderCommand command) {
        Order order = orderPort.findByReference(command.orderReference())
                .orElseThrow(() -> new OrderNotFoundException(command.orderReference()));
        if (order.status() != OrderStatus.PENDING) {
            throw new OrderCannotBeCancelledException(command.orderReference());
        }

        Order cancelledOrder = new Order(
                order.reference(),
                order.festivalGoerId(),
                order.items(),
                order.totalCost(),
                OrderStatus.CANCELLED,
                order.contributions()
        );

        orderPort.save(cancelledOrder);
        if (order.contributions().isEmpty()) {
            tokenBalancePort.refund(order.festivalGoerId(), order.totalCost());
            return;
        }
        for (OrderContribution contribution : order.contributions()) {
            tokenBalancePort.refund(contribution.festivalGoerId(), contribution.contributedTokens());
        }
    }
}
