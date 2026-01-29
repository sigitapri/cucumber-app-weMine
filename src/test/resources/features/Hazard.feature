@regression @hazard
Feature: hazard
  Background:
    Given the user opens the WeMine app
    And user input a registered username "reporter"
    And verify redirect to microsoft login
    And user logs in with valid microsoft password "Password123"
    And verify download master data success
    Then verify message promp user to restart after download master data displayed

  Scenario: Create new report
    Given user on homepage
    And user open menu hazard
    And user button create report
    And user input report name
    And user select location
    And user select sublocation
    And user select area
    And user attach evidence
    And user select PIC
    And user submit report
    Then verify success create new report







