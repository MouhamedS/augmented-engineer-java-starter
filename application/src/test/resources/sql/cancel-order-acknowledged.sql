INSERT INTO catalog_items (item_name, drink_token_cost, food_token_cost, stock_quantity)
VALUES ('Mojito', 2, 0, 5);

INSERT INTO festival_goer_token_balances (festival_goer_id, drink_tokens, food_tokens)
VALUES ('festival-goer-cancel-123', 6, 8);

INSERT INTO orders (
    order_reference,
    festival_goer_id,
    status,
    drink_token_cost,
    food_token_cost
)
VALUES (
    'ORDER-CANCEL-123',
    'festival-goer-cancel-123',
    'ACKNOWLEDGED',
    4,
    0
);

INSERT INTO order_items (
    order_id,
    item_name,
    quantity,
    drink_token_cost,
    food_token_cost
)
SELECT id, 'Mojito', 2, 4, 0
FROM orders
WHERE order_reference = 'ORDER-CANCEL-123';
