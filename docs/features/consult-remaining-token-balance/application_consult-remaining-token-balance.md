# Consult Remaining Token Balance — Application Module

**Context**
A festival goer must be able to consult their token balances through the API. The application exposes this operation and presents the drink and food balances returned by the domain separately.

**Acceptance Criteria**
```gherkin
Feature: Consult remaining token balance through the API
  Scenario: 1 - Return a festival goer's current token balances
    Given a festival goer has 4 drink tokens and 7 food tokens remaining
    When the festival goer requests their token balance through the API
    Then the response reports 4 drink tokens and 7 food tokens separately

  Scenario: 2 - Return zero balances
    Given a festival goer has no drink tokens and no food tokens remaining
    When the festival goer requests their token balance through the API
    Then the response reports zero for both token types
```
