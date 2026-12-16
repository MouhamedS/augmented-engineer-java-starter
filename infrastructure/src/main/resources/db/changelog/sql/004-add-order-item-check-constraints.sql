ALTER TABLE order_items
    ADD CONSTRAINT chk_order_item_quantity CHECK (quantity > 0);

ALTER TABLE order_items
    ADD CONSTRAINT chk_order_item_drink_cost CHECK (drink_token_cost >= 0);

ALTER TABLE order_items
    ADD CONSTRAINT chk_order_item_food_cost CHECK (food_token_cost >= 0);
