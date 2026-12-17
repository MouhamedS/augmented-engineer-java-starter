package com.it.exalt.belair.infrastructure.order.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_contributions")
public class OrderContributionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderEntity order;

    @Column(name = "festival_goer_id", nullable = false)
    private String festivalGoerId;

    @Column(name = "drink_tokens", nullable = false)
    private int drinkTokens;

    @Column(name = "food_tokens", nullable = false)
    private int foodTokens;

    protected OrderContributionEntity() {
    }

    public OrderContributionEntity(String festivalGoerId, int drinkTokens, int foodTokens) {
        this.festivalGoerId = festivalGoerId;
        this.drinkTokens = drinkTokens;
        this.foodTokens = foodTokens;
    }

    void setOrder(OrderEntity order) {
        this.order = order;
    }

    public String getFestivalGoerId() {
        return festivalGoerId;
    }

    public int getDrinkTokens() {
        return drinkTokens;
    }

    public int getFoodTokens() {
        return foodTokens;
    }
}
