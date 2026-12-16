package com.it.exalt.belair.domain.order;

public record OrderLine(String itemName, int quantity, TokenCost totalCost) {
}
