# Send Water Reminders — Application Module

**Context**
The application must coordinate scheduled water reminders for festival goers, using the normal hourly schedule or the more frequent schedule for those who drank more than three alcoholic drinks in the past hour.

**Acceptance Criteria**
```gherkin
Feature: Coordinate scheduled water reminders
  Scenario: 1 - Send a scheduled reminder during festival hours
    Given a festival goer is due a reminder and the current time is between 11:00 and 19:00
    When the reminder operation runs
    Then the application requests a friendly responsible-drinking reminder to be delivered

  Scenario: 2 - Skip reminders outside festival hours
    Given the current time is before 11:00 or after 19:00
    When the reminder operation runs
    Then the application does not request a reminder to be delivered
```
