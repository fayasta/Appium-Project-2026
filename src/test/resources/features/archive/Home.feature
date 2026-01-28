Feature: Home Screen
  As a logged-in user
  I want to interact with the home screen
  So that I can navigate to different sections of the app

  Background:
    Given I am logged in to the application
    And I am on the home screen

  @smoke @home
  Scenario: Verify home screen is displayed after login
    Then the home screen title should be displayed
    And the welcome message should contain the username

  @home @navigation
  Scenario: Navigate to profile from home screen
    When I click the menu button
    And I click the profile button
    Then I should be on the profile screen

  @home @navigation
  Scenario: Navigate to settings from home screen
    When I click the menu button
    And I click the settings button
    Then I should be on the settings screen

  @home @search
  Scenario: Perform search from home screen
    When I enter "test query" in the search field
    Then search results should be displayed

  @home @notifications
  Scenario: View notifications
    When I click the notification icon
    Then the notification panel should be displayed

  @home @ui
  Scenario: Verify home screen elements
    Then the menu button should be displayed
    And the welcome message should be displayed
    And the notification icon should be displayed

  @home @logout
  Scenario: Logout from home screen
    When I click the menu button
    And I click the logout button
    Then I should be on the login screen
    And the login button should be displayed

  @home @navigation
  Scenario Outline: Navigate to different sections
    When I click the menu button
    And I select "<section>" from the menu
    Then I should be on the "<expected_screen>" screen

    Examples:
      | section  | expected_screen |
      | Profile  | profile         |
      | Settings | settings        |
