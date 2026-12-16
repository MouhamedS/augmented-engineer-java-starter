package com.it.exalt.belair.domain.order;

public record TokenCost(int drinkTokens, int foodTokens) {

    public TokenCost {
        if (drinkTokens < 0 || foodTokens < 0) {
            throw new IllegalArgumentException("Token costs must not be negative");
        }
    }

    public TokenCost multiply(int quantity) {
        return new TokenCost(
                Math.multiplyExact(drinkTokens, quantity),
                Math.multiplyExact(foodTokens, quantity)
        );
    }

    public TokenCost add(TokenCost other) {
        return new TokenCost(
                Math.addExact(drinkTokens, other.drinkTokens),
                Math.addExact(foodTokens, other.foodTokens)
        );
    }
}
