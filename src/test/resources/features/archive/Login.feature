Feature: User Login
  As a user
  I want to be able to login to the application
  So that I can access my account

  Background:
    Given I am on the login screen

  @smoke @login
  Scenario: Successful login with valid credentials
    When I enter username "testuser@example.com"
    And I enter password "testPassword123"
    And I click the login button
    Then I should see the home screen

  @login @negative
  Scenario: Login with invalid username
    When I enter username "invaliduser@example.com"
    And I enter password "testPassword123"
    And I click the login button
    Then I should see an error message

  @login @negative
  Scenario: Login with invalid password
    When I enter username "testuser@example.com"
    And I enter password "wrongPassword"
    And I click the login button
    Then I should see an error message

  @login @negative
  Scenario: Login with empty credentials
    When I click the login button
    Then the login button should be disabled

  @login
  Scenario Outline: Login with multiple user credentials
    When I enter username "<username>"
    And I enter password "<password>"
    And I click the login button
    Then I should see "<expected_result>"

    Examples:
      | username              | password        | expected_result |
      | admin@example.com     | adminPass123    | home screen     |
      | user@example.com      | userPass123     | home screen     |
      | guest@example.com     | guestPass123    | home screen     |
      | invalid@example.com   | wrongPass       | error message   |

  @login @ui
  Scenario: Verify login screen elements are displayed
    Then the username field should be displayed
    And the password field should be displayed
    And the login button should be displayed
    And the forgot password link should be displayed

  @login
  Scenario: Navigate to forgot password
    When I click the forgot password link
    Then I should be on the forgot password screen
