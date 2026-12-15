# Place a Group Order — Application Module

**Context**
A group needs to submit one order with token contributions from multiple festival goers through the application API.

**Acceptance Criteria**
```gherkin
Feature: Submit a group order through the API
  Scenario: 1 - Submit a group order with sufficient contributions
    Given each contribution is provided by a festival goer and the pooled tokens cover the order
    When the group submits its order through the API
    Then the application returns one successful group order

  Scenario: 2 - Report insufficient pooled tokens
    Given the pooled contributions do not cover the order cost
    When the group submits its order through the API
    Then the application reports that the group order cannot be placed
```
