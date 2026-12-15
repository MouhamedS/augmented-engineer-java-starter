# Mark an Order as Ready — Application Module

**Context**
A bartender needs to mark a fulfilled order ready through the application API so the festival goer can be notified to pick it up.

**Acceptance Criteria**
```gherkin
Feature: Mark an order ready through the API
  Scenario: 1 - Mark a fulfilled order ready and notify its owner
    Given enough prepared items are available to fulfill the order
    When the bartender marks it ready through the API
    Then the application reports the ready status and notifies the festival goer

  Scenario: 2 - Report insufficient prepared items
    Given there are not enough prepared items to fulfill the order
    When the bartender attempts to mark it ready through the API
    Then the application reports that the status change is not allowed
```
