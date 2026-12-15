# Consult Remaining Token Balance — Domain Module

**Context**
A festival goer wants to know their remaining token balance. The domain must expose drink and food token balances separately for the current day and prevent negative balances. Each festival day starts with 6 drink tokens and 9 food tokens; unspent tokens do not carry over to the next day.

**Acceptance Criteria**
```gherkin
Feature: Consult remaining token balance
  Scenario: 1 - Return the current balances separately
    Given a festival goer has 4 drink tokens and 7 food tokens remaining today
    When the domain balance is consulted
    Then it returns 4 drink tokens and 7 food tokens

  Scenario: 2 - Allow a zero balance
    Given a festival goer has no drink tokens and no food tokens remaining today
    When the domain balance is consulted
    Then it returns zero for both token types

  Scenario: 3 - Start a festival day with its daily allowances
    Given a festival goer starts a new festival day
    When the daily token balance is established
    Then it contains 6 drink tokens and 9 food tokens
    And unspent tokens from the previous day are not carried over

  Scenario: 4 - Reject a negative token balance
    Given a festival goer has a token balance
    When a negative balance is attempted for either token type
    Then the domain rejects that balance
```
