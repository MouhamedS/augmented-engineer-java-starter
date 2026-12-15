# Send Water Reminders — Domain Module

**Context**
Festival goers should receive friendly water reminders encouraging responsible drinking. Reminders are sent every hour between 11:00 and 19:00, and every 30 minutes for a festival goer who drank more than three alcoholic drinks in the past hour.

**Acceptance Criteria**
```gherkin
Feature: Determine water reminder eligibility and frequency
  Scenario: 1 - Increase reminder frequency after more than three alcoholic drinks
    Given a festival goer drank more than 3 alcoholic drinks in the past hour
    And the current time is between 11:00 and 19:00
    When the reminder schedule is evaluated
    Then the festival goer is eligible for a reminder every 30 minutes

  Scenario: 2 - Do not send reminders outside festival hours
    Given the current time is before 11:00 or after 19:00
    When the reminder schedule is evaluated
    Then no water reminder is scheduled
```
