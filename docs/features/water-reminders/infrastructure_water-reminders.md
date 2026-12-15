# Send Water Reminders — Infrastructure Module

**Context**
Infrastructure must support scheduled delivery of water reminders and obtain the recent alcoholic drink count needed to apply the hourly or 30-minute schedule.

**Acceptance Criteria**
```gherkin
Feature: Schedule and deliver water reminders
  Scenario: 1 - Deliver a due reminder during festival hours
    Given a festival goer is due a water reminder during festival hours
    When the scheduled reminder is dispatched
    Then a friendly message encouraging responsible drinking is delivered

  Scenario: 2 - Use the more frequent schedule when required
    Given a festival goer drank more than 3 alcoholic drinks in the past hour
    When reminder eligibility is evaluated during festival hours
    Then the next reminder is scheduled for 30 minutes later
```
