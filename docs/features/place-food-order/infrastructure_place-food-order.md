# Place a Food Order — Infrastructure Module

**Context**
Food orders and their token balance changes must be persisted so that accepted orders are available to the system and rejected orders do not leave partial changes.

**Acceptance Criteria**
```gherkin
Feature: Persist a food order
  Scenario: 1 - Persist an accepted food order
    Given a valid food order has been accepted by the domain
    When the order is saved
    Then the order and its food items are persisted

  Scenario: 2 - Do not persist a rejected food order
    Given a food order has been rejected because the token balance is insufficient
    When the order operation completes
    Then no order or token deduction is persisted
```
