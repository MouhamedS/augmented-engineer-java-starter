# Transfer Tokens — Application Module

**Context**
A festival goer needs to propose a token transfer through the application API, and the recipient needs to confirm or decline it.

**Acceptance Criteria**
```gherkin
Feature: Transfer tokens through the API
  Scenario: 1 - Propose a valid transfer and request recipient confirmation
    Given the requested transfer respects the per-type limit and the sender's balance
    When the sender proposes it through the API
    Then the application records the pending transfer and requests recipient confirmation

  Scenario: 2 - Confirm a pending transfer as the recipient
    Given a token transfer is awaiting confirmation from its recipient
    When the recipient confirms it through the API
    Then the application reports that the transfer is confirmed
```
