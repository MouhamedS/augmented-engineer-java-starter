package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.PlaceOrderCommand;

public record CreateOrderRequest(String festivalGoerId, String itemName, int quantity) {

    public PlaceOrderCommand toCommand() {
        return new PlaceOrderCommand(festivalGoerId, itemName, quantity);
    }
}
