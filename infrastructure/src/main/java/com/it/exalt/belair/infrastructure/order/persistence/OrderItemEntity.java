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
@Table(name = "order_items")
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderEntity order;

    @Column(name = "item_name", nullable = false)
    private String itemName;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "drink_token_cost", nullable = false)
    private int drinkTokenCost;

    @Column(name = "food_token_cost", nullable = false)
    private int foodTokenCost;

    protected OrderItemEntity() {
    }

    public OrderItemEntity(
            String itemName,
            int quantity,
            int drinkTokenCost,
            int foodTokenCost
    ) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.drinkTokenCost = drinkTokenCost;
        this.foodTokenCost = foodTokenCost;
    }

    void setOrder(OrderEntity order) {
        this.order = order;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getDrinkTokenCost() {
        return drinkTokenCost;
    }

    public int getFoodTokenCost() {
        return foodTokenCost;
    }
}
