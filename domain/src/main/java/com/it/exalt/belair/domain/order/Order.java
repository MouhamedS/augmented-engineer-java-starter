package com.it.exalt.belair.domain.order;

public record Order(
        String id,
        String festivalGoerId,
        String itemName,
        int quantity,
        OrderStatus status
) {
}
