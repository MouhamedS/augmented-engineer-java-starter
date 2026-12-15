# Acknowledge an Order — Infrastructure Module

**Context**
The system must persist an order's acknowledgment and estimated readiness time and deliver the corresponding preparation notification to the festival goer.

**Acceptance Criteria**
```gherkin
Feature: Persist and notify order acknowledgment
  Scenario: 1 - Persist acknowledgment and readiness estimate
    Given the bartender has acknowledged an order and an estimate has been calculated
    When the acknowledgment is saved
    Then the order status and readiness estimate are persisted

  Scenario: 2 - Deliver the preparation notification
    Given an order acknowledgment has been persisted
    When its notification is dispatched
    Then the festival goer is informed that the order is being prepared
```
