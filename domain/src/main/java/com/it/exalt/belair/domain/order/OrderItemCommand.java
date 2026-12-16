package com.it.exalt.belair.domain.order;

public record OrderItemCommand(String itemName, int quantity) {

    public OrderItemCommand {
        if (itemName == null || itemName.isBlank()) {
            throw new IllegalArgumentException("Item name must not be blank");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Item quantity must be positive");
        }
    }
}
