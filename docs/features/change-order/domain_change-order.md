# Change an Order — Domain Module

**Context**
A festival goer can add or remove items from an order before the bartender acknowledges it, provided the revised order remains within their token balances. Changes to an acknowledged order must instead be submitted as a request for bartender review.

**Acceptance Criteria**
```gherkin
Feature: Change an order
  Scenario: 1 - Change an order that has not been acknowledged
    Given a festival goer's order has not been acknowledged
    When they add or remove items and the revised cost fits their token balances
    Then the domain accepts the revised order

  Scenario: 2 - Request a change to an acknowledged order
    Given a festival goer's order has been acknowledged
    When they request to change its items
    Then the domain records a change request for bartender review without directly changing the order
```
