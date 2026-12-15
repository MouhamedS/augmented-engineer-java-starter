# Acknowledge an Order — Domain Module

**Context**
A bartender acknowledges an order to indicate that preparation has begun. The domain calculates readiness estimates using the order composition: one minute per non-alcoholic drink type, two minutes per regular alcoholic drink, three minutes per premium alcoholic drink, two minutes per snack type, and ten minutes per meal type plus the longest drink preparation time for meals. Meal preparation can run in parallel with drinks.

**Acceptance Criteria**
```gherkin
Feature: Acknowledge an order and estimate readiness
  Scenario: 1 - Calculate preparation time for mixed drinks and snacks
    Given an order contains 1 non-alcoholic drink type, 2 regular alcoholic drinks, 1 premium alcoholic drink, and 2 snack types
    When the bartender acknowledges the order
    Then the drink and snack preparation estimate is 12 minutes

  Scenario: 2 - Include the longest drink preparation time for meals
    Given an order contains 2 meal types and its longest drink preparation time is 4 minutes
    When the bartender acknowledges the order
    Then the meal preparation estimate is 24 minutes
```
