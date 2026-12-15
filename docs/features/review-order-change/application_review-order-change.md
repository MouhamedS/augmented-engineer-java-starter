# Review an Acknowledged Order Change — Application Module

**Context**
A bartender needs to review and accept or reject a requested change to an acknowledged order through the application API.

**Acceptance Criteria**
```gherkin
Feature: Review an acknowledged order change through the API
  Scenario: 1 - Accept an eligible change request
    Given a prepared item can be transferred to another order
    When the bartender accepts the request through the API
    Then the application returns the updated order and readiness estimate

  Scenario: 2 - Reject an ineligible change request
    Given no prepared item can be transferred to another order
    When the bartender attempts to accept the request through the API
    Then the application reports that the request cannot be accepted
```
