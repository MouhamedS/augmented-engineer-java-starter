# Place a Group Order — Application Module

**Context**
A group needs to submit one order with token contributions from multiple festival goers through the application API.

**Acceptance Criteria**
```gherkin
Feature: Submit a group order through the API
  Scenario: 1 - Submit a group order with sufficient contributions
    Given each contribution is provided by a festival goer and the pooled tokens cover the order
    When the group submits its order through POST /api/group-orders
    Then the application returns one created order

  Scenario: 2 - Report insufficient pooled tokens
    Given the pooled contributions do not cover the order cost
    When the group submits its order through POST /api/group-orders
    Then the application reports that the group order cannot be placed
```

## API Contract

The request contains the requested items and each festival goer's maximum token
contribution. Contributions are allocated in request order; only the tokens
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

The endpoint returns `201 Created` with one order response using the same
response shape as an individual order. See the [Order API](../../api/order-api.md) for the full
response shape.

The endpoint returns `409 Conflict` without a body when the pooled contributions do not cover the
order cost, when a contributor's balance cannot cover their allocated share, or when an item is out
of stock. No order, token deduction, or stock deduction is persisted.

Canceling the created order refunds each contributor the amount actually allocated to the order.
