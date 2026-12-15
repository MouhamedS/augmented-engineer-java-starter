package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.Order;

public record OrderResponse(String orderId, String status) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(order.id(), order.status().name());
    }
}
