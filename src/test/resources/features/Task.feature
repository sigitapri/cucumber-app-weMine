@regression @task
Feature: Task
  Background:
    Given the user opens the WeMine app
    And user input a registered username "reporter"
    And verify redirect to microsoft login
    And user logs in with valid microsoft password "Password123"
    And verify download master data success
    Then verify message promp user to restart after download master data displayed

  Scenario: Check new report
    Given user on homepage
    When user tap icon notification
    And user tap new report notification assigned
    And verify redirect to follow up task form
    And user attach evidence
    And user select resolution date
    And user select co obrserve
    And user tap button submit
    Then verify new report success validated