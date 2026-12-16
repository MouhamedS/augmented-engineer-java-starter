package com.it.exalt.belair.infrastructure.order.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "festival_goer_token_balances")
public class FestivalGoerTokenBalanceEntity {

    @Id
    @Column(name = "festival_goer_id", nullable = false)
    private String festivalGoerId;

    @Column(name = "drink_tokens", nullable = false)
    private int drinkTokens;

    @Column(name = "food_tokens", nullable = false)
    private int foodTokens;

    protected FestivalGoerTokenBalanceEntity() {
    }
}
