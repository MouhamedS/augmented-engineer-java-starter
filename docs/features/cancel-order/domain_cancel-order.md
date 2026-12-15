# Cancel an Order — Domain Module

**Context**
A festival goer can cancel an order only before the bartender acknowledges it. Cancellation refunds the tokens used and produces a confirmation.

**Acceptance Criteria**
```gherkin
Feature: Cancel an order
  Scenario: 1 - Cancel an unacknowledged order and refund its tokens
    Given an order has not been acknowledged
    When the festival goer cancels it
    Then the order is canceled and the tokens used are refunded

  Scenario: 2 - Reject cancellation after acknowledgment
    Given an order has been acknowledged
    When the festival goer attempts to cancel it
    Then the domain rejects the cancellation and does not refund its tokens
```
