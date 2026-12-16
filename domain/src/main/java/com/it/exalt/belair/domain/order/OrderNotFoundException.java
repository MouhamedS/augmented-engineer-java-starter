package com.it.exalt.belair.domain.order;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(OrderReference orderReference) {
        super("Order not found: " + orderReference.value());
    }
}
