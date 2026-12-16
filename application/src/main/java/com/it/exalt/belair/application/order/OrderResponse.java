package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.Order;
import com.it.exalt.belair.domain.order.OrderLine;
import com.it.exalt.belair.domain.order.TokenCost;

import java.util.List;

public record OrderResponse(
        String orderId,
        String status,
        List<OrderItemResponse> items,
        TokenCostResponse totalCost
) {

    public OrderResponse {
        items = List.copyOf(items);
    }

    public static OrderResponse from(Order order) {
        List<OrderItemResponse> items = order.items().stream()
                .map(OrderItemResponse::from)
                .toList();
        return new OrderResponse(
                order.reference().value(),
                order.status().name(),
                items,
                TokenCostResponse.from(order.totalCost())
        );
    }

    public record OrderItemResponse(String itemName, int quantity, TokenCostResponse totalCost) {

        private static OrderItemResponse from(OrderLine orderLine) {
            return new OrderItemResponse(
                    orderLine.itemName(),
                    orderLine.quantity(),
                    TokenCostResponse.from(orderLine.totalCost())
            );
        }
    }

    public record TokenCostResponse(int drinkTokens, int foodTokens) {

        private static TokenCostResponse from(TokenCost tokenCost) {
            return new TokenCostResponse(tokenCost.drinkTokens(), tokenCost.foodTokens());
        }
    }
}
