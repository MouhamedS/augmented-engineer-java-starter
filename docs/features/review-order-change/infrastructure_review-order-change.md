# Review an Acknowledged Order Change — Infrastructure Module

**Context**
The system must persist a bartender's decision on an acknowledged-order change request and, when accepted, save the revised order and updated readiness estimate.

**Acceptance Criteria**
```gherkin
Feature: Persist an acknowledged order change decision
  Scenario: 1 - Persist an accepted change and its new estimate
    Given an acknowledged-order change has been accepted
    When the decision is saved
    Then the revised order, decision, and updated readiness estimate are persisted

  Scenario: 2 - Persist a rejected change without modifying the order
    Given an acknowledged-order change has been rejected
    When the decision is saved
    Then the rejection is recorded and the existing order remains unchanged
```
