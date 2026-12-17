ALTER SEQUENCE order_reference_sequence RESTART WITH 1;

INSERT INTO catalog_items (item_name, drink_token_cost, food_token_cost, stock_quantity)
VALUES ('Mojito', 2, 0, 5);

INSERT INTO festival_goer_token_balances (festival_goer_id, drink_tokens, food_tokens)
VALUES
    ('festival-goer-123', 1, 0),
    ('festival-goer-456', 1, 0);
