package com.it.exalt.belair.domain.order;

public class OrderCannotBeCancelledException extends RuntimeException {

    public OrderCannotBeCancelledException(OrderReference orderReference) {
        super("Order cannot be cancelled: " + orderReference.value());
    }
}
