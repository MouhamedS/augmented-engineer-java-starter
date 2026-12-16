package com.it.exalt.belair.domain.order;

public class CancelOrderUseCase {

    private final OrderPort orderPort;
    private final TokenBalancePort tokenBalancePort;

    public CancelOrderUseCase(OrderPort orderPort, TokenBalancePort tokenBalancePort) {
        this.orderPort = orderPort;
        this.tokenBalancePort = tokenBalancePort;
    }

    public void execute(CancelOrderCommand command) {
        Order order = orderPort.findByReference(command.orderReference()).orElseThrow();
        Order cancelledOrder = new Order(
                order.reference(),
                order.festivalGoerId(),
                order.items(),
                order.totalCost(),
                OrderStatus.ANNULEE
        );

        orderPort.save(cancelledOrder);
        tokenBalancePort.refund(order.festivalGoerId(), order.totalCost());
    }
}
