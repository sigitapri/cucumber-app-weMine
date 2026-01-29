@regression @login
Feature: Login
  Scenario: User signs in WeMine
    Given the user opens the WeMine app
    And user input a registered username "reporter"
    And verify redirect to microsoft login
    And user logs in with valid microsoft password "Password123"
    And verify download master data success
    Then verify message promp user to restart after download master data displayed

  Scenario: User sign in with unregister username
    Given the user opens the WeMine app
    And user input unregistered username "retppoter"
    Then verify display an error message username

  Scenario: User sign in with invalid password
    Given the user opens the WeMine app
    And user input a registered username "reporter"
    And verify redirect to microsoft login
    And user logs in with invalid microsoft password "pssss123123"
    Then verify display an error message password
