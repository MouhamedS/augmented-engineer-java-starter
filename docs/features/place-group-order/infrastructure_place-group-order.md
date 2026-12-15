# Place a Group Order — Infrastructure Module

**Context**
The accepted group order and the contributions made by its festival goers must be stored consistently.

**Acceptance Criteria**
```gherkin
Feature: Persist a group order
  Scenario: 1 - Persist the group order and its contributions
    Given a group order has been accepted
    When it is saved
    Then the single order and each festival goer's contribution are persisted

  Scenario: 2 - Avoid partial contribution deductions
    Given the pooled contributions are insufficient and the order is rejected
    When the group order operation completes
    Then no order or contributor token deduction is persisted
```
