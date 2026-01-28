Feature: TestApp iOS Native Application
  As a QA engineer
  I want to test the iOS TestApp native application
  So that I can verify mobile app functionality

  @smoke @ios @native
  Scenario: Verify TestApp launches successfully
    Given I launch the TestApp iOS application
    Then I should see the main screen of TestApp

  @regression @ios @native
  Scenario: Enter text in input field and verify display
    Given I launch the TestApp iOS application
    When I enter text "Hello TestApp" in the first text field
    Then the text "Hello TestApp" should be displayed in the field

  @regression @ios @native
  Scenario: Compute sum of two numbers
    Given I launch the TestApp iOS application
    When I enter "10" in the first number field
    And I enter "20" in the second number field
    And I tap the compute sum button
    Then I should see the result "30" displayed

  @regression @ios @native
  Scenario: Navigate and interact with UI elements
    Given I launch the TestApp iOS application
    When I tap on the show alert button
    Then I should see an alert dialog
    When I dismiss the alert
    Then the alert should be closed


