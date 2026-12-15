package com.it.exalt.belair.domain.order;

public class ItemOutOfStockException extends RuntimeException {

    public ItemOutOfStockException(String itemName) {
        super("Item is out of stock: " + itemName);
    }
}
