# Cancel an Order — Infrastructure Module

**Context**
Order cancellation and token refunds must be persisted consistently, while a rejected cancellation must not alter either the order or the token balance.

**Acceptance Criteria**
```gherkin
Feature: Persist order cancellation
  Scenario: 1 - Persist cancellation and token refund
    Given cancellation of an unacknowledged order has been accepted
    When the cancellation is saved
    Then the canceled status and token refund are persisted

  Scenario: 2 - Leave an acknowledged order unchanged
    Given cancellation of an acknowledged order has been rejected
    When the cancellation operation completes
    Then neither the order nor the token balances are changed

  Scenario: 3 - Refund each contributor of a canceled group order
    Given a canceled group order has recorded contributions
    When the cancellation is persisted
    Then each contributor's token balance is refunded by their recorded contribution
```
