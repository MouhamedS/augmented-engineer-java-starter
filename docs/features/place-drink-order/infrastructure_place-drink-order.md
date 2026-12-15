# Place a Drink Order — Infrastructure Module

**Context**
Drink orders and their token balance changes must be persisted so that accepted orders are available to the system and rejected orders do not leave partial changes.

**Acceptance Criteria**
```gherkin
Feature: Persist a drink order
  Scenario: 1 - Persist an accepted drink order
    Given a valid drink order has been accepted by the domain
    When the order is saved
    Then the order and its drink items are persisted

  Scenario: 2 - Do not persist a rejected drink order
    Given a drink order has been rejected because the token balance is insufficient
    When the order operation completes
    Then no order or token deduction is persisted
```
