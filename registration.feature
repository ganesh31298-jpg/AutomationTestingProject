Feature: Registration Functionality

  Scenario: Valid Registration
    Given User opens registration page
    When User enters registration details
    And User clicks register button
    Then Account should be created successfully