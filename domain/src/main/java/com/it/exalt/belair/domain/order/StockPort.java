package com.it.exalt.belair.domain.order;

public interface StockPort {

    boolean isAvailable(String itemName, int quantity);

    boolean deductIfAvailable(String itemName, int quantity);
}
