Feature: Login Functionality

  Scenario: Valid Login
    Given User launches the browser
    When User enters valid email and password
    And User clicks login button
    Then User should login successfully