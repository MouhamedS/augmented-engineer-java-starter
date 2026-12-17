# Place a Group Order — Domain Module

**Context**
Festival goers can pool token contributions to place one group order. The order is valid only when the contributions cover its total cost, and it follows the same ordering rules as an individual order.

Each contribution is a maximum amount offered by one festival goer. The use
case allocates tokens in request order, separately by token type, and debits
only the amount required to cover the order. The allocated contributions remain
part of the order so cancellation can refund each contributor.

**Acceptance Criteria**
```gherkin
Feature: Place a group order
  Scenario: 1 - Accept an order covered by pooled tokens
    Given multiple festival goers contribute tokens sufficient for the group order
    When the domain evaluates the group order
    Then it accepts the order as a single order

  Scenario: 2 - Reject an order not covered by pooled tokens
    Given the group contributions are insufficient for the order cost
    When the domain evaluates the group order
    Then it rejects the order without making any contributor balance negative

  Scenario: 3 - Debit only the required part of an offered contribution
    Given the pooled contribution offers exceed the order cost
    When the domain evaluates the group order
    Then it debits only the amount required from contributors in request order
```
