# Cancel an Order — Domain Module

**Context**
A festival goer can cancel an order only before the bartender acknowledges it. Cancellation refunds the tokens used and produces a confirmation.

Cancellation applies only to orders with status `PENDING`. For an individual order, the order total
is refunded to the festival goer. For a group order, each recorded contribution is refunded to the
contributor who paid it. An unknown order reference is rejected, and an `ACKNOWLEDGED` or already
`CANCELLED` order is rejected without any refund.

**Acceptance Criteria**
```gherkin
Feature: Cancel an order
  Scenario: 1 - Cancel an unacknowledged order and refund its tokens
    Given an order has not been acknowledged
    When the festival goer cancels it
    Then the order is canceled and the tokens used are refunded

  Scenario: 2 - Reject cancellation after acknowledgment
    Given an order has been acknowledged
    When the festival goer attempts to cancel it
    Then the domain rejects the cancellation and does not refund its tokens

  Scenario: 3 - Refund each contributor of a canceled group order
    Given a group order has recorded contributions from several festival goers
    When the group order is canceled
    Then each contributor is refunded the tokens they actually contributed
```
