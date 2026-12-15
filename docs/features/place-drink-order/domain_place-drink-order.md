# Place a Drink Order — Domain Module

**Context**
A festival goer can order alcoholic and non-alcoholic drinks. The domain applies the token cost for each drink type and prevents a purchase that exceeds the available drink token balance.

**Acceptance Criteria**
```gherkin
Feature: Place a drink order
  Scenario: 1 - Calculate drink token costs
    Given an order contains a non-alcoholic drink, a regular alcoholic drink, and a premium alcoholic drink
    When the domain calculates the drink token cost
    Then the cost is 3 drink tokens

  Scenario: 2 - Reject an order that exceeds the drink token balance
    Given a festival goer has 1 drink token
    When they attempt to order a premium alcoholic drink
    Then the domain rejects the order without making the token balance negative
```
