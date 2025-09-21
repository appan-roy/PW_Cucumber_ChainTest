@TC02 @sanity @regression
Feature: Verify add remove element functionality

  Scenario: User is able to add / remove element
    Given The add remove element page is opened
    When User clicks on "Add Element" button
    Then User should be able to add element successfully
    When User clicks on "Delete" button
    Then User should be able to remove element successfully