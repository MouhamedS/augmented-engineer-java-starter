package com.it.exalt.belair.domain.order;

import java.util.List;

public record Order(
        OrderReference reference,
        String festivalGoerId,
        List<OrderLine> items,
        TokenCost totalCost,
        OrderStatus status
) {

    public Order {
        items = List.copyOf(items);
    }
}
