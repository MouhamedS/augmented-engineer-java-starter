# Cancel an Order — Application Module

**Context**
A festival goer needs to cancel an eligible order through the application API and receive confirmation of the outcome.

**API Contract**
- `DELETE /api/orders/{orderReference}` cancels an unacknowledged order and returns `204 No Content`.
- The request returns `409 Conflict` if the order has been acknowledged or already canceled.
- The request returns `404 Not Found` if no order has the supplied reference.
- Error responses have no body. See the [Order API](../../api/order-api.md) for the complete contract.

Canceling a group order refunds each recorded contributor; canceling an individual order refunds
the festival goer who placed it.

**Acceptance Criteria**
```gherkin
Feature: Cancel an order through the API
  Scenario: 1 - Confirm cancellation of an unacknowledged order
    Given an order has not been acknowledged
    When the festival goer requests its cancellation through the API
    Then the application confirms that the order was canceled

  Scenario: 2 - Report that an acknowledged order cannot be canceled
    Given an order has been acknowledged
    When the festival goer requests its cancellation through the API
    Then the application reports that cancellation is not allowed

  Scenario: 3 - Report an unknown order reference
    Given no order has the supplied reference
    When the festival goer requests its cancellation through the API
    Then the application reports that the order was not found
```
