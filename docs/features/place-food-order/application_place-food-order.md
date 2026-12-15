# Place a Food Order — Application Module

**Context**
A festival goer needs to submit a food order through the application API and receive the result of the operation.

**Acceptance Criteria**
```gherkin
Feature: Submit a food order through the API
  Scenario: 1 - Accept an affordable food order
    Given a festival goer has enough food tokens for the requested snacks and meals
    When they submit a food order through the API
    Then the application returns a successful order result with the ordered food

  Scenario: 2 - Report insufficient food tokens
    Given a festival goer has fewer food tokens than the requested food requires
    When they submit the food order through the API
    Then the application reports that the order cannot be placed
```
