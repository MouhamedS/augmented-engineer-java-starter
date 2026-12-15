# Change an Order — Application Module

**Context**
A festival goer needs to modify an order or request a change through the application API, with behavior depending on whether the bartender has acknowledged it.

**Acceptance Criteria**
```gherkin
Feature: Change an order through the API
  Scenario: 1 - Submit an affordable change before acknowledgment
    Given the bartender has not acknowledged the order
    When the festival goer submits an affordable item change through the API
    Then the application returns the updated order

  Scenario: 2 - Forward a change request after acknowledgment
    Given the bartender has acknowledged the order
    When the festival goer submits a requested change through the API
    Then the application records the request for bartender review
```
