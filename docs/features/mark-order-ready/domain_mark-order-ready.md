# Mark an Order as Ready — Domain Module

**Context**
A bartender can mark an order ready only when enough items have been prepared to fulfill it. The festival goer is then told that the order is ready for pickup.

**Acceptance Criteria**
```gherkin
Feature: Mark an order as ready
  Scenario: 1 - Mark an order ready when all requested items are prepared
    Given enough prepared items are available to fulfill the order
    When the bartender marks the order as ready
    Then the domain changes its status to ready

  Scenario: 2 - Reject ready status when prepared items are insufficient
    Given there are not enough prepared items to fulfill the order
    When the bartender attempts to mark the order as ready
    Then the domain rejects the status change
```
