package com.it.exalt.belair.domain.order;

public interface TokenBalancePort {

    boolean debitIfSufficient(String festivalGoerId, TokenCost cost);

    void refund(String festivalGoerId, TokenCost cost);
}
