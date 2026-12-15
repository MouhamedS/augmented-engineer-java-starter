# Transfer Tokens — Domain Module

**Context**
A festival goer can transfer up to three tokens of each type to another festival goer. The recipient must confirm the transfer, and the sender's balance must not become negative.

**Acceptance Criteria**
```gherkin
Feature: Transfer tokens
  Scenario: 1 - Allow a transfer within the per-type limit and available balance
    Given the sender has enough tokens and transfers no more than 3 tokens of each type
    When the transfer is proposed
    Then the domain records it as awaiting recipient confirmation

  Scenario: 2 - Reject an excessive or unaffordable transfer
    Given the transfer exceeds 3 tokens of a type or the sender lacks those tokens
    When the transfer is proposed
    Then the domain rejects it without making the sender's balance negative
```
