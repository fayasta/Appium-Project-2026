package com.appium.test.stepdefinitions;

import com.appium.framework.config.DriverFactory;
import com.appium.framework.pages.web.SauceDemoCartPage;
import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for SauceDemo Cart and Checkout
 */
public class SauceDemoCartSteps {

    private AppiumDriver driver;
    private SauceDemoCartPage cartPage;

    /**
     * Initialize cart page
     */
    private void initializeCartPage() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
        }
        if (cartPage == null) {
            cartPage = new SauceDemoCartPage(driver);
        }
    }

    @Then("I should be on the cart page")
    public void iShouldBeOnTheCartPage() {
        try {
            initializeCartPage();
            LoggerUtil.info("Verifying cart page is displayed");

            boolean isDisplayed = cartPage.isCartPageDisplayed();
            Assert.assertTrue(isDisplayed, "Cart page should be displayed");

            String pageTitle = cartPage.getPageTitle();
            LoggerUtil.info("Cart page title: " + pageTitle);

            LoggerUtil.info("Successfully verified cart page");
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify cart page", e);
            throw e;
        }
    }

    @Then("the cart should contain {int} item(s)")
    public void theCartShouldContainItems(int expectedCount) {
        try {
            initializeCartPage();
            LoggerUtil.info("Verifying cart contains " + expectedCount + " item(s)");

            int actualCount = cartPage.getCartItemCount();
            Assert.assertEquals(actualCount, expectedCount,
                    "Cart should contain " + expectedCount + " item(s), but contains " + actualCount);

            LoggerUtil.info("Cart contains correct number of items: " + actualCount);
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify cart item count", e);
            throw e;
        }
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContainProduct(String productName) {
        try {
            initializeCartPage();
            LoggerUtil.info("Verifying cart contains: " + productName);

            boolean isInCart = cartPage.isProductInCart(productName);
            Assert.assertTrue(isInCart, "Cart should contain: " + productName);

            LoggerUtil.info("Product found in cart: " + productName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify product in cart: " + productName, e);
            throw e;
        }
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        try {
            initializeCartPage();
            LoggerUtil.info("Proceeding to checkout");

            cartPage.clickCheckout();
            LoggerUtil.info("Successfully clicked checkout button");
        } catch (Exception e) {
            LoggerUtil.error("Failed to proceed to checkout", e);
            throw e;
        }
    }

    @When("I fill checkout information with first name {string}, last name {string}, and postal code {string}")
    public void iFillCheckoutInformation(String firstName, String lastName, String postalCode) {
        try {
            initializeCartPage();
            LoggerUtil.info("Filling checkout information");

            cartPage.fillCheckoutInformation(firstName, lastName, postalCode);
            LoggerUtil.info("Successfully filled checkout information");
        } catch (Exception e) {
            LoggerUtil.error("Failed to fill checkout information", e);
            throw e;
        }
    }

    @When("I click continue")
    public void iClickContinue() {
        try {
            initializeCartPage();
            LoggerUtil.info("Clicking continue button");

            cartPage.clickContinue();
            LoggerUtil.info("Successfully clicked continue");
        } catch (Exception e) {
            LoggerUtil.error("Failed to click continue", e);
            throw e;
        }
    }

    @When("I click finish")
    public void iClickFinish() {
        try {
            initializeCartPage();
            LoggerUtil.info("Clicking finish button");

            cartPage.clickFinish();
            LoggerUtil.info("Successfully clicked finish");
        } catch (Exception e) {
            LoggerUtil.error("Failed to click finish", e);
            throw e;
        }
    }

    @When("I complete the checkout with first name {string}, last name {string}, and postal code {string}")
    public void iCompleteTheCheckout(String firstName, String lastName, String postalCode) {
        try {
            initializeCartPage();
            LoggerUtil.info("Completing full checkout process");

            cartPage.completeCheckout(firstName, lastName, postalCode);
            LoggerUtil.info("Successfully completed checkout");
        } catch (Exception e) {
            LoggerUtil.error("Failed to complete checkout", e);
            throw e;
        }
    }

    @Then("I should see the order confirmation")
    public void iShouldSeeTheOrderConfirmation() {
        try {
            initializeCartPage();
            LoggerUtil.info("Verifying order confirmation");

            boolean isComplete = cartPage.isOrderComplete();
            Assert.assertTrue(isComplete, "Order confirmation should be displayed");

            String message = cartPage.getOrderCompleteMessage();
            LoggerUtil.info("Order confirmation message: " + message);

            Assert.assertTrue(message.contains("Thank you") || message.contains("complete"),
                    "Order confirmation message should indicate success");

            LoggerUtil.info("Order successfully completed");
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify order confirmation", e);
            throw e;
        }
    }

    @Then("the order confirmation should say {string}")
    public void theOrderConfirmationShouldSay(String expectedMessage) {
        try {
            initializeCartPage();
            LoggerUtil.info("Verifying order confirmation message");

            String actualMessage = cartPage.getOrderCompleteMessage();
            Assert.assertTrue(actualMessage.contains(expectedMessage),
                    "Order confirmation should contain: " + expectedMessage + ", but was: " + actualMessage);

            LoggerUtil.info("Order confirmation message verified: " + actualMessage);
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify order confirmation message", e);
            throw e;
        }
    }

    @When("I remove the first item from cart")
    public void iRemoveTheFirstItemFromCart() {
        try {
            initializeCartPage();
            LoggerUtil.info("Removing first item from cart");

            cartPage.removeFirstItem();
            LoggerUtil.info("Successfully removed first item");
        } catch (Exception e) {
            LoggerUtil.error("Failed to remove item from cart", e);
            throw e;
        }
    }

    @When("I click continue shopping")
    public void iClickContinueShopping() {
        try {
            initializeCartPage();
            LoggerUtil.info("Clicking continue shopping");

            cartPage.clickContinueShopping();
            LoggerUtil.info("Successfully clicked continue shopping");
        } catch (Exception e) {
            LoggerUtil.error("Failed to click continue shopping", e);
            throw e;
        }
    }
}
