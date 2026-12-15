# Change an Order — Infrastructure Module

**Context**
Accepted changes to unacknowledged orders and change requests for acknowledged orders must be persisted without applying a requested change prematurely.

**Acceptance Criteria**
```gherkin
Feature: Persist order changes and change requests
  Scenario: 1 - Save an accepted change to an unacknowledged order
    Given a change to an unacknowledged order is accepted
    When the change is saved
    Then the updated items and token balance changes are persisted

  Scenario: 2 - Save an acknowledged-order change request
    Given a change to an acknowledged order has been requested
    When the request is saved
    Then the change request is persisted without replacing the acknowledged order items
```
