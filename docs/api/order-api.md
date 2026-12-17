# Order API

This reference documents the REST endpoints currently exposed by the Application module. All
requests and responses use `application/json`, except `204 No Content` responses which have no body.

## Error Model

Domain errors are mapped by `GlobalExceptionHandler` to HTTP status codes without a response body:

| Exception | HTTP status |
|-----------|-------------|
| `ItemOutOfStockException` | `409 Conflict` |
| `InsufficientTokenBalanceException` | `409 Conflict` |
| `InsufficientGroupContributionsException` | `409 Conflict` |
| `OrderCannotBeCancelledException` | `409 Conflict` |
| `OrderNotFoundException` | `404 Not Found` |

Request records reject contradictory or missing item fields with `IllegalArgumentException`; these
exceptions are not mapped by `GlobalExceptionHandler` in the current implementation.

## Create an Individual Order

`POST /api/orders`

The request contains the festival goer identifier and either an `items` list or the legacy
`itemName` and `quantity` pair. The two forms must not be combined.

Multi-item request:

```json
{
  "festivalGoerId": "festival-goer-123",
  "items": [
    {"itemName": "Mojito", "quantity": 2},
    {"itemName": "Sandwich", "quantity": 1}
  ]
}
```

Single-item request:

```json
{
  "festivalGoerId": "festival-goer-123",
  "itemName": "Mojito",
  "quantity": 2
}
```

Response `201 Created`:

```json
{
  "orderId": "ORDER-00000001",
  "status": "PENDING",
  "items": [
    {
      "itemName": "Mojito",
      "quantity": 2,
      "totalCost": {"drinkTokens": 4, "foodTokens": 0}
    },
    {
      "itemName": "Sandwich",
      "quantity": 1,
      "totalCost": {"drinkTokens": 0, "foodTokens": 3}
    }
  ],
  "totalCost": {"drinkTokens": 4, "foodTokens": 3}
}
```

Errors:

- `409 Conflict` when an item is out of stock or the festival goer's drink or food token balance is
  insufficient. No order or token deduction is persisted.

## Create a Group Order

`POST /api/group-orders`

The request contains the requested items and each festival goer's maximum token contribution.
Contributions are allocated in request order, separately for each token type, and only the tokens
needed to cover the order cost are deducted.

```json
{
  "items": [
    {"itemName": "Mojito", "quantity": 1}
  ],
  "contributions": [
    {"festivalGoerId": "festival-goer-123", "drinkTokens": 1, "foodTokens": 0},
    {"festivalGoerId": "festival-goer-456", "drinkTokens": 1, "foodTokens": 0}
  ]
}
```

Response `201 Created`: one order using the same response shape as an individual order.

Errors:

- `409 Conflict` when the pooled contributions do not cover the order cost, when a contributor's
  balance cannot cover their allocated share, or when an item is out of stock. No order, token
  deduction, or stock deduction is persisted.

Canceling the resulting order refunds each contributor the amount recorded in
`order_contributions`.

## Cancel an Order

`DELETE /api/orders/{orderReference}`

Response `204 No Content` when the order is `PENDING`. The order status becomes `CANCELLED` and the
debited tokens are refunded to the festival goer for an individual order, or to each contributor
for a group order.

Errors:

- `404 Not Found` when no order has the supplied reference.
- `409 Conflict` when the order is `ACKNOWLEDGED` or already `CANCELLED`. Neither the order nor the
  token balances are changed.

## Order Status

| Status | Meaning |
|--------|---------|
| `PENDING` | Order created and not yet acknowledged; it can be canceled |
| `ACKNOWLEDGED` | Order acknowledged by the bartender; cancellation is rejected |
| `CANCELLED` | Order canceled and tokens refunded |
