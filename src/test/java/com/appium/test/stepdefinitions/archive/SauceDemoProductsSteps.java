package com.appium.test.stepdefinitions;

import com.appium.framework.config.DriverFactory;
import com.appium.framework.pages.web.SauceDemoProductsPage;
import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for SauceDemo Products page
 */
public class SauceDemoProductsSteps {

    private AppiumDriver driver;
    private SauceDemoProductsPage productsPage;

    /**
     * Initialize products page
     */
    private void initializeProductsPage() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
        }
        if (productsPage == null) {
            productsPage = new SauceDemoProductsPage(driver);
        }
    }

    @Then("I should be on the products page")
    public void iShouldBeOnTheProductsPage() {
        try {
            initializeProductsPage();
            LoggerUtil.info("Verifying products page is displayed");

            boolean isDisplayed = productsPage.isProductsPageDisplayed();
            Assert.assertTrue(isDisplayed, "Products page should be displayed");

            String pageTitle = productsPage.getPageTitle();
            LoggerUtil.info("Products page title: " + pageTitle);

            Assert.assertEquals(pageTitle, "Products", "Page title should be 'Products'");
            LoggerUtil.info("Successfully verified products page");
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify products page", e);
            throw e;
        }
    }

    @When("I add {string} to cart")
    public void iAddProductToCart(String productName) {
        try {
            initializeProductsPage();
            LoggerUtil.info("Adding product to cart: " + productName);

            productsPage.addProductToCart(productName);
            LoggerUtil.info("Successfully added product to cart: " + productName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to add product to cart: " + productName, e);
            throw e;
        }
    }

    @When("I add the first product to cart")
    public void iAddTheFirstProductToCart() {
        try {
            initializeProductsPage();
            LoggerUtil.info("Adding first product to cart");

            productsPage.addFirstProductToCart();
            LoggerUtil.info("Successfully added first product to cart");
        } catch (Exception e) {
            LoggerUtil.error("Failed to add first product to cart", e);
            throw e;
        }
    }

    @When("I click on the shopping cart")
    public void iClickOnTheShoppingCart() {
        try {
            initializeProductsPage();
            LoggerUtil.info("Clicking on shopping cart");

            productsPage.clickShoppingCart();
            LoggerUtil.info("Successfully clicked shopping cart");
        } catch (Exception e) {
            LoggerUtil.error("Failed to click shopping cart", e);
            throw e;
        }
    }

    @Then("the cart should show {int} item(s)")
    public void theCartShouldShowItems(int expectedCount) {
        try {
            initializeProductsPage();
            LoggerUtil.info("Verifying cart item count");

            int actualCount = productsPage.getCartItemCount();
            Assert.assertEquals(actualCount, expectedCount,
                    "Cart should have " + expectedCount + " item(s), but has " + actualCount);

            LoggerUtil.info("Cart has correct number of items: " + actualCount);
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify cart item count", e);
            throw e;
        }
    }

    @Then("the product {string} should be added to cart")
    public void theProductShouldBeAddedToCart(String productName) {
        try {
            initializeProductsPage();
            LoggerUtil.info("Verifying product is added to cart: " + productName);

            boolean isAdded = productsPage.isProductAddedToCart(productName);
            Assert.assertTrue(isAdded, "Product should be added to cart: " + productName);

            LoggerUtil.info("Product successfully added to cart: " + productName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify product in cart: " + productName, e);
            throw e;
        }
    }

    @Then("I should see {int} products displayed")
    public void iShouldSeeProductsDisplayed(int expectedCount) {
        try {
            initializeProductsPage();
            LoggerUtil.info("Verifying number of products displayed");

            int actualCount = productsPage.getProductCount();
            Assert.assertEquals(actualCount, expectedCount,
                    "Should display " + expectedCount + " products, but displaying " + actualCount);

            LoggerUtil.info("Products displayed: " + actualCount);
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify product count", e);
            throw e;
        }
    }
}
