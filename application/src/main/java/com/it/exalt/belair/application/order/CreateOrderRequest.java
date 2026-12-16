package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.PlaceOrderCommand;

import java.util.List;

public record CreateOrderRequest(
        String festivalGoerId,
        List<CreateOrderItemRequest> items,
        String itemName,
        Integer quantity
) {

    public CreateOrderRequest {
        if (items != null && (itemName != null || quantity != null)) {
            throw new IllegalArgumentException("Provide items or a single item, not both");
        }
        if (items != null) {
            items = List.copyOf(items);
        }
    }

    public PlaceOrderCommand toCommand() {
        if (items != null) {
            return new PlaceOrderCommand(
                    festivalGoerId,
                    items.stream().map(CreateOrderItemRequest::toCommand).toList()
            );
        }
        if (itemName != null && quantity != null) {
            return new PlaceOrderCommand(festivalGoerId, itemName, quantity);
        }
        throw new IllegalArgumentException("Provide at least one order item");
    }
}
