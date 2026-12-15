# Transfer Tokens — Infrastructure Module

**Context**
Token transfer requests and recipient decisions must be persisted so that pending transfers can be confirmed and completed without losing their status.

**Acceptance Criteria**
```gherkin
Feature: Persist token transfers
  Scenario: 1 - Persist a proposed transfer as pending
    Given a valid token transfer has been proposed
    When it is saved
    Then its sender, recipient, token amounts, and pending status are persisted

  Scenario: 2 - Persist the recipient's confirmation
    Given a transfer is pending recipient confirmation
    When the recipient confirms it
    Then the confirmed status and resulting token balance changes are persisted
```
