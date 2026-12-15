# Mark an Order as Ready — Infrastructure Module

**Context**
The ready status must be persisted only after the domain accepts the transition, and the festival goer must receive a pickup notification.

**Acceptance Criteria**
```gherkin
Feature: Persist order readiness and notify its owner
  Scenario: 1 - Persist an accepted ready status
    Given the order has enough prepared items and the ready transition is accepted
    When the status change is saved
    Then the ready status is persisted and a pickup notification is dispatched

  Scenario: 2 - Do not persist a rejected ready status
    Given the ready transition has been rejected because prepared items are insufficient
    When the status change operation completes
    Then the order status remains unchanged and no pickup notification is dispatched
```
