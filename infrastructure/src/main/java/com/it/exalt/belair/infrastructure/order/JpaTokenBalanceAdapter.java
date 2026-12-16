package com.it.exalt.belair.infrastructure.order;

import com.it.exalt.belair.domain.order.TokenBalancePort;
import com.it.exalt.belair.domain.order.TokenCost;
import com.it.exalt.belair.infrastructure.order.persistence.FestivalGoerTokenBalanceJpaRepository;

public class JpaTokenBalanceAdapter implements TokenBalancePort {

    private final FestivalGoerTokenBalanceJpaRepository tokenBalanceJpaRepository;

    public JpaTokenBalanceAdapter(FestivalGoerTokenBalanceJpaRepository tokenBalanceJpaRepository) {
        this.tokenBalanceJpaRepository = tokenBalanceJpaRepository;
    }

    @Override
    public boolean debitIfSufficient(String festivalGoerId, TokenCost cost) {
        return tokenBalanceJpaRepository.debitIfSufficient(
                festivalGoerId,
                cost.drinkTokens(),
                cost.foodTokens()
        ) == 1;
    }
}
