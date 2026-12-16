package com.it.exalt.belair.domain.order;

import java.util.List;

public record PlaceOrderCommand(String festivalGoerId, List<OrderItemCommand> items) {

    public PlaceOrderCommand {
        items = List.copyOf(items);
        if (items.isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one item");
        }
    }

    public PlaceOrderCommand(String festivalGoerId, String itemName, int quantity) {
        this(festivalGoerId, List.of(new OrderItemCommand(itemName, quantity)));
    }
}
