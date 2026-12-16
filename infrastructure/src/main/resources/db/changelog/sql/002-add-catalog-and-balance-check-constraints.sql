ALTER TABLE catalog_items
    ADD CONSTRAINT chk_catalog_drink_cost CHECK (drink_token_cost >= 0);

ALTER TABLE catalog_items
    ADD CONSTRAINT chk_catalog_food_cost CHECK (food_token_cost >= 0);

ALTER TABLE catalog_items
    ADD CONSTRAINT chk_catalog_stock CHECK (stock_quantity >= 0);

ALTER TABLE festival_goer_token_balances
    ADD CONSTRAINT chk_balance_drink_tokens CHECK (drink_tokens >= 0);

ALTER TABLE festival_goer_token_balances
    ADD CONSTRAINT chk_balance_food_tokens CHECK (food_tokens >= 0);
