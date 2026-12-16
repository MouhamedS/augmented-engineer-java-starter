package com.it.exalt.belair.domain.order;

public record OrderReference(String value) {

    public OrderReference {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Order reference must not be blank");
        }
    }
}
