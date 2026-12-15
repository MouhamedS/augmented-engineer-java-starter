# Consult Remaining Token Balance — Infrastructure Module

**Context**
To support token balance consultations, the infrastructure adapter must load the festival goer's balances from persistence and provide the two token types to the domain separately.

**Acceptance Criteria**
```gherkin
Feature: Load remaining token balance
  Scenario: 1 - Load both token balances for a festival goer
    Given persistence contains 4 drink tokens and 7 food tokens for a festival goer
    When the festival goer's token balance is loaded
    Then the result contains 4 drink tokens and 7 food tokens separately

  Scenario: 2 - Load zero balances
    Given persistence contains zero drink tokens and zero food tokens for a festival goer
    When the festival goer's token balance is loaded
    Then the result contains zero for both token types
```
