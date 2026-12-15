# Acknowledge an Order — Application Module

**Context**
A bartender needs to acknowledge an order through the application and provide the festival goer with the preparation status and estimated readiness time.

**Acceptance Criteria**
```gherkin
Feature: Acknowledge an order through the API
  Scenario: 1 - Acknowledge an order and return its readiness estimate
    Given an order can be acknowledged
    When the bartender acknowledges it through the API
    Then the application reports that preparation has begun and returns the estimated readiness time

  Scenario: 2 - Notify the festival goer of acknowledgment
    Given an order has been acknowledged
    When the acknowledgment result is processed
    Then the festival goer is notified that the order is being prepared
```
