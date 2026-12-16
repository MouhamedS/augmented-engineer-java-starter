ALTER TABLE orders
    ADD CONSTRAINT chk_order_drink_cost CHECK (drink_token_cost >= 0);

ALTER TABLE orders
    ADD CONSTRAINT chk_order_food_cost CHECK (food_token_cost >= 0);
