package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.OrderItemCommand;

public record CreateOrderItemRequest(String itemName, int quantity) {

    public OrderItemCommand toCommand() {
        return new OrderItemCommand(itemName, quantity);
    }
}
