package com.it.exalt.belair.domain.order;

public record PlaceOrderCommand(String festivalGoerId, String itemName, int quantity) {
}
