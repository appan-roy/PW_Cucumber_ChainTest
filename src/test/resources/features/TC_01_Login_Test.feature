@TC01 @smoke @regression
Feature: Verify login functionality

  Scenario: User is able to login to application
    Given The login page is opened
    When User enters the username "tomsmith"
    And User enters the password "SuperSecretPassword!"
    And User clicks on login button
    Then User should be able to login successfully
    When User clicks on logout button
    Then User should be able to logout successfully