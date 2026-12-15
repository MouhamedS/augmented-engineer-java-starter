# Place a Multi-Item Order — Application Module

**Context**
A festival goer needs to submit multiple drink and food items as a single order through the application API.

**Acceptance Criteria**
```gherkin
Feature: Submit a multi-item order through the API
  Scenario: 1 - Submit an affordable order with available items
    Given the requested items are in stock and the festival goer has sufficient tokens
    When they submit an order containing multiple items through the API
    Then the application returns one successful order containing those items

  Scenario: 2 - Report an unavailable item without a partial order
    Given at least one requested item is out of stock
    When they submit the multi-item order through the API
    Then the application reports that the order cannot be placed and creates no partial order
```
