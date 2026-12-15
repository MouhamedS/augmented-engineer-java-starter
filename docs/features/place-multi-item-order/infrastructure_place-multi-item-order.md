# Place a Multi-Item Order — Infrastructure Module

**Context**
An accepted multi-item order must be saved as one order with all requested items. Stock and token changes must not be partially persisted when the order is rejected.

**Acceptance Criteria**
```gherkin
Feature: Persist a multi-item order atomically
  Scenario: 1 - Persist all items in an accepted order
    Given every requested item is available and the order is accepted
    When the order is saved
    Then the order and all its items are persisted together

  Scenario: 2 - Avoid partial persistence for an unavailable item
    Given an order is rejected because one requested item is out of stock
    When the order operation completes
    Then no order, stock deduction, or token deduction is persisted
```
