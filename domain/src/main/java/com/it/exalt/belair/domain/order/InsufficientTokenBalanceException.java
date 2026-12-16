package com.it.exalt.belair.domain.order;

public class InsufficientTokenBalanceException extends RuntimeException {

    public InsufficientTokenBalanceException(String festivalGoerId) {
        super("Insufficient token balance for festival goer: " + festivalGoerId);
    }
}
