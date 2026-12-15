# Place a Drink Order — Application Module

**Context**
A festival goer needs to submit a drink order through the application API and receive the result of the operation.

**Acceptance Criteria**
```gherkin
Feature: Submit a drink order through the API
  Scenario: 1 - Accept an affordable drink order
    Given a festival goer has enough drink tokens for the requested drinks
    When they submit a drink order through the API
    Then the application returns a successful order result with the ordered drinks

  Scenario: 2 - Report insufficient drink tokens
    Given a festival goer has fewer drink tokens than the requested drinks require
    When they submit the drink order through the API
    Then the application reports that the order cannot be placed
```
