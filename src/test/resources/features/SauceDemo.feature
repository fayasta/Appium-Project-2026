Feature: SauceDemo Website E-commerce Flow
  As a user
  I want to be able to shop on SauceDemo website
  So that I can test the mobile browser functionality

  @smoke @saucedemo @browser
  Scenario: Successful login to SauceDemo website
    Given I navigate to SauceDemo website
    When I enter username "standard_user" on SauceDemo
    And I enter password "secret_sauce" on SauceDemo
    And I click the login button on SauceDemo
    Then I should be on the products page

  @saucedemo @browser @shopping
  Scenario: Add product to cart and checkout
    Given I navigate to SauceDemo website
    When I enter username "standard_user" on SauceDemo
    And I enter password "secret_sauce" on SauceDemo
    And I click the login button on SauceDemo
    Then I should be on the products page
    When I add "Sauce Labs Backpack" to cart
    When I click on the shopping cart
    Then I should be on the cart page
    And the cart should contain "Sauce Labs Backpack"
    When I proceed to checkout
    And I fill checkout information with first name "John", last name "Doe", and postal code "12345"
    And I click continue
    And I click finish
    Then I should see the order confirmation
    And the order confirmation should say "Thank you for your order"


  @saucedemo @browser @shopping
  Scenario: Add multiple products to cart
    Given I navigate to SauceDemo website
    When I enter username "standard_user" on SauceDemo
    And I enter password "secret_sauce" on SauceDemo
    And I click the login button on SauceDemo
    Then I should be on the products page
    When I add "Sauce Labs Backpack" to cart
    And I add "Sauce Labs Bike Light" to cart
    #Then the cart should show 2 item(s)
    When I click on the shopping cart
    Then I should be on the cart page
    #And the cart should contain 2 item(s)
    And the cart should contain "Sauce Labs Backpack"
    And the cart should contain "Sauce Labs Bike Light"
