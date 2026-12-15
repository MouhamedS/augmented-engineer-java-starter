# Place a Multi-Item Order — Domain Module

**Context**
A festival goer can place one order containing several items. The order must fit both token balances and must not be fulfilled if any requested item is out of stock.

**Acceptance Criteria**
```gherkin
Feature: Place a multi-item order
  Scenario: 1 - Accept an order when all items and token balances are available
    Given every requested item is in stock and the festival goer has sufficient tokens of each type
    When the domain evaluates the multi-item order
    Then the order is accepted with the total cost calculated separately for each token type

  Scenario: 2 - Reject the entire order when an item is out of stock
    Given at least one requested item is out of stock
    When the domain evaluates the multi-item order
    Then the entire order is rejected without charging tokens or ordering other items
```
