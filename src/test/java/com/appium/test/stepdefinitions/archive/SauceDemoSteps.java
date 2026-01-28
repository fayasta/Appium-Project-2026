package com.appium.test.stepdefinitions;

import com.appium.framework.config.DriverFactory;
import com.appium.framework.pages.web.SauceDemoLoginPage;
import com.appium.framework.pages.web.SauceDemoProductsPage;
import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for SauceDemo website tests
 */
public class SauceDemoSteps {

    private AppiumDriver driver;
    private SauceDemoLoginPage loginPage;
    private SauceDemoProductsPage productsPage;

    /**
     * Navigate to SauceDemo website
     */
    @Given("I navigate to SauceDemo website")
    public void iNavigateToSauceDemoWebsite() {
        try {
            driver = DriverFactory.getDriver();
            loginPage = new SauceDemoLoginPage(driver);

            // Get the browser URL from configuration
            String browserUrl = DriverFactory.getConfig().getBrowserUrl();
            LoggerUtil.info("Navigating to SauceDemo website: " + browserUrl);

            loginPage.navigateToUrl(browserUrl);
            LoggerUtil.info("Successfully navigated to SauceDemo website");
        } catch (Exception e) {
            LoggerUtil.error("Failed to navigate to SauceDemo website", e);
            throw e;
        }
    }

    /**
     * Enter username on SauceDemo login page
     *
     * @param username Username to enter
     */
    @When("I enter username {string} on SauceDemo")
    public void iEnterUsernameOnSauceDemo(String username) {
        try {
            LoggerUtil.info("Entering username: " + username);
            loginPage.enterUsername(username);
        } catch (Exception e) {
            LoggerUtil.error("Failed to enter username", e);
            throw e;
        }
    }

    /**
     * Enter password on SauceDemo login page
     *
     * @param password Password to enter
     */
    @And("I enter password {string} on SauceDemo")
    public void iEnterPasswordOnSauceDemo(String password) {
        try {
            LoggerUtil.info("Entering password");
            loginPage.enterPassword(password);
        } catch (Exception e) {
            LoggerUtil.error("Failed to enter password", e);
            throw e;
        }
    }

    /**
     * Click the login button on SauceDemo
     */
    @And("I click the login button on SauceDemo")
    public void iClickTheLoginButtonOnSauceDemo() {
        try {
            LoggerUtil.info("Clicking login button");
            loginPage.clickLoginButton();

            // Dismiss Safari "Save Password" prompt if it appears
            loginPage.dismissSafariSavePasswordPrompt();
        } catch (Exception e) {
            LoggerUtil.error("Failed to click login button", e);
            throw e;
        }
    }

    /**
     * Wait for specified number of seconds
     *
     * @param seconds Number of seconds to wait
     */
    @And("I wait for {int} seconds")
    public void iWaitForSeconds(int seconds) {
        try {
            LoggerUtil.info("Waiting for " + seconds + " seconds");
            Thread.sleep(seconds * 1000L);
            LoggerUtil.info("Finished waiting for " + seconds + " seconds");
        } catch (InterruptedException e) {
            LoggerUtil.error("Wait was interrupted", e);
            Thread.currentThread().interrupt();
            throw new RuntimeException("Wait was interrupted", e);
        }
    }
}
