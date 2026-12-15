package com.it.exalt.belair.domain.order;

public interface StockPort {

    boolean isAvailable(String itemName, int quantity);
}
