package com.it.exalt.belair.domain.order;

import java.util.List;

public record Order(
        OrderReference reference,
        String festivalGoerId,
        List<OrderLine> items,
        TokenCost totalCost,
        OrderStatus status,
        List<OrderContribution> contributions
) {

    public Order {
        items = List.copyOf(items);
        contributions = List.copyOf(contributions);
    }

    public Order(
            OrderReference reference,
            String festivalGoerId,
            List<OrderLine> items,
            TokenCost totalCost,
            OrderStatus status
    ) {
        this(reference, festivalGoerId, items, totalCost, status, List.of());
    }
}
