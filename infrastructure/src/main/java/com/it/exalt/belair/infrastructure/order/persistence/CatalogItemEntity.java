package com.it.exalt.belair.infrastructure.order.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "catalog_items")
public class CatalogItemEntity {

    @Id
    @Column(name = "item_name", nullable = false)
    private String itemName;

    @Column(name = "drink_token_cost", nullable = false)
    private int drinkTokenCost;

    @Column(name = "food_token_cost", nullable = false)
    private int foodTokenCost;

    @Column(name = "stock_quantity", nullable = false)
    private int stockQuantity;

    protected CatalogItemEntity() {
    }

    public String getItemName() {
        return itemName;
    }

    public int getDrinkTokenCost() {
        return drinkTokenCost;
    }

    public int getFoodTokenCost() {
        return foodTokenCost;
    }
}
