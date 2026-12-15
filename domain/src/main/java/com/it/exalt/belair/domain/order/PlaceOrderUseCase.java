package com.it.exalt.belair.domain.order;

import java.util.UUID;

public class PlaceOrderUseCase {

    private final StockPort stockPort;
    private final OrderPort orderPort;

    public PlaceOrderUseCase(StockPort stockPort, OrderPort orderPort) {
        this.stockPort = stockPort;
        this.orderPort = orderPort;
    }

    public Order execute(PlaceOrderCommand command) {
        if (!stockPort.isAvailable(command.itemName(), command.quantity())) {
            throw new ItemOutOfStockException(command.itemName());
        }

        Order order = new Order(
                UUID.randomUUID().toString(),
                command.festivalGoerId(),
                command.itemName(),
                command.quantity(),
                OrderStatus.EN_ATTENTE
        );
        orderPort.save(order);
        return order;
    }
}
