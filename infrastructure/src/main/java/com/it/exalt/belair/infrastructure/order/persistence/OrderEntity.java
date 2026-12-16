package com.it.exalt.belair.infrastructure.order.persistence;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_reference", nullable = false, unique = true)
    private String orderReference;

    @Column(name = "festival_goer_id", nullable = false)
    private String festivalGoerId;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "drink_token_cost", nullable = false)
    private int drinkTokenCost;

    @Column(name = "food_token_cost", nullable = false)
    private int foodTokenCost;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItemEntity> items = new ArrayList<>();

    protected OrderEntity() {
    }

    public OrderEntity(
            String orderReference,
            String festivalGoerId,
            String status,
            int drinkTokenCost,
            int foodTokenCost,
            List<OrderItemEntity> items
    ) {
        this.orderReference = orderReference;
        this.festivalGoerId = festivalGoerId;
        this.status = status;
        this.drinkTokenCost = drinkTokenCost;
        this.foodTokenCost = foodTokenCost;
        items.forEach(this::addItem);
    }

    private void addItem(OrderItemEntity item) {
        items.add(item);
        item.setOrder(this);
    }

    public String getOrderReference() {
        return orderReference;
    }

    public String getFestivalGoerId() {
        return festivalGoerId;
    }

    public String getStatus() {
        return status;
    }

    public int getDrinkTokenCost() {
        return drinkTokenCost;
    }

    public int getFoodTokenCost() {
        return foodTokenCost;
    }

    public List<OrderItemEntity> getItems() {
        return items;
    }

    public void updateStatus(String status) {
        this.status = status;
    }
}
