# Place a Group Order — Infrastructure Module

**Context**
The accepted group order and the actual token amounts deducted from its
festival goers must be stored consistently. The persisted contribution records
allow cancellation to refund the correct contributors.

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

  Scenario: 3 - Persist only the allocated contribution amounts
    Given contribution offers exceed the order cost
    When the group order is saved
    Then each contributor's actual deducted amount is persisted with the order
```
