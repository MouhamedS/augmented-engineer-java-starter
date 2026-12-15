# Review an Acknowledged Order Change — Domain Module

**Context**
A bartender reviews a change request for an acknowledged order. The request can be accepted only if at least one already prepared item can be transferred to another order. After acceptance, the festival goer receives an updated readiness estimate.

**Acceptance Criteria**
```gherkin
Feature: Review an acknowledged order change
  Scenario: 1 - Accept a request when a prepared item can be transferred
    Given at least one item already prepared for the order can be transferred to another order
    When the bartender accepts the requested change
    Then the domain applies the change and provides an updated readiness estimate

  Scenario: 2 - Reject a request when no prepared item can be transferred
    Given no item already prepared for the order can be transferred to another order
    When the bartender attempts to accept the requested change
    Then the domain rejects the change
```
