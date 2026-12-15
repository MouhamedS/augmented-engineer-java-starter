# Place a Food Order — Domain Module

**Context**
A festival goer can order snacks and meals using food tokens. Snacks cost 1 food token and meals cost 3 food tokens.

**Acceptance Criteria**
```gherkin
Feature: Place a food order
  Scenario: 1 - Calculate the cost of snacks and meals
    Given an order contains one snack and one meal
    When the domain calculates its food token cost
    Then the cost is 4 food tokens

  Scenario: 2 - Reject a food order that exceeds the balance
    Given a festival goer has 2 food tokens
    When they attempt to order a meal
    Then the domain rejects the order without making the food token balance negative
```
