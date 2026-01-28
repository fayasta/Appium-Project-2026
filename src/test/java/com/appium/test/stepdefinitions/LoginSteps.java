package com.appium.test.stepdefinitions;

import com.appium.framework.config.DriverFactory;
import com.appium.framework.config.PlatformType;
import com.appium.framework.pages.android.LoginPage_Android;
import com.appium.framework.pages.ios.LoginPage_iOS;
import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for Login feature
 * Demonstrates platform-specific page object usage
 */
public class LoginSteps {

    private AppiumDriver driver;
    private LoginPage_Android loginPageAndroid;
    private LoginPage_iOS loginPageIOS;
    private PlatformType platformType;

    /**
     * Initialize page objects based on platform
     */
    private void initializePageObjects() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
            platformType = Hooks.getPlatformType();

            if (platformType.isAndroid()) {
                loginPageAndroid = new LoginPage_Android(driver);
                LoggerUtil.info("Initialized Android login page");
            } else {
                loginPageIOS = new LoginPage_iOS(driver);
                LoggerUtil.info("Initialized iOS login page");
            }
        }
    }

    @Given("I am on the login screen")
    public void iAmOnTheLoginScreen() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying login screen is displayed");

        boolean isLoginScreenDisplayed = platformType.isAndroid()
                ? loginPageAndroid.isUsernameFieldDisplayed()
                : loginPageIOS.isUsernameFieldDisplayed();

        Assert.assertTrue(isLoginScreenDisplayed, "Login screen is not displayed");
        LoggerUtil.info("Login screen verified successfully");
    }

    @When("I enter username {string}")
    public void iEnterUsername(String username) {
        initializePageObjects();
        LoggerUtil.logTestStep("Entering username: " + username);

        if (platformType.isAndroid()) {
            loginPageAndroid.enterUsername(username);
        } else {
            loginPageIOS.enterUsername(username);
        }
    }

    @When("I enter password {string}")
    public void iEnterPassword(String password) {
        initializePageObjects();
        LoggerUtil.logTestStep("Entering password");

        if (platformType.isAndroid()) {
            loginPageAndroid.enterPassword(password);
        } else {
            loginPageIOS.enterPassword(password);
        }
    }

    @When("I click the login button")
    public void iClickTheLoginButton() {
        initializePageObjects();
        LoggerUtil.logTestStep("Clicking login button");

        if (platformType.isAndroid()) {
            loginPageAndroid.clickLoginButton();
        } else {
            loginPageIOS.clickLoginButton();
        }
    }

    @Then("I should see an error message")
    public void iShouldSeeAnErrorMessage() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying error message is displayed");

        boolean isErrorDisplayed = platformType.isAndroid()
                ? loginPageAndroid.isErrorMessageDisplayed()
                : loginPageIOS.isErrorMessageDisplayed();

        Assert.assertTrue(isErrorDisplayed, "Error message is not displayed");
        LoggerUtil.info("Error message verified successfully");
    }

    @Then("the login button should be disabled")
    public void theLoginButtonShouldBeDisabled() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying login button is disabled");

        boolean isButtonEnabled = platformType.isAndroid()
                ? loginPageAndroid.isLoginButtonEnabled()
                : loginPageIOS.isLoginButtonEnabled();

        Assert.assertFalse(isButtonEnabled, "Login button should be disabled but it's enabled");
        LoggerUtil.info("Login button disabled state verified successfully");
    }

    @Then("the username field should be displayed")
    public void theUsernameFieldShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying username field is displayed");

        boolean isUsernameDisplayed = platformType.isAndroid()
                ? loginPageAndroid.isUsernameFieldDisplayed()
                : loginPageIOS.isUsernameFieldDisplayed();

        Assert.assertTrue(isUsernameDisplayed, "Username field is not displayed");
        LoggerUtil.info("Username field verified successfully");
    }

    @Then("the password field should be displayed")
    public void thePasswordFieldShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying password field is displayed");

        boolean isPasswordDisplayed = platformType.isAndroid()
                ? loginPageAndroid.isPasswordFieldDisplayed()
                : loginPageIOS.isPasswordFieldDisplayed();

        Assert.assertTrue(isPasswordDisplayed, "Password field is not displayed");
        LoggerUtil.info("Password field verified successfully");
    }

    @Then("the login button should be displayed")
    public void theLoginButtonShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying login button is displayed");

        boolean isLoginButtonDisplayed = platformType.isAndroid()
                ? loginPageAndroid.isLoginButtonDisplayed()
                : loginPageIOS.isLoginButtonDisplayed();

        Assert.assertTrue(isLoginButtonDisplayed, "Login button is not displayed");
        LoggerUtil.info("Login button verified successfully");
    }

    @Then("the forgot password link should be displayed")
    public void theForgotPasswordLinkShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying forgot password link is displayed");

        // Note: This is a placeholder - you would implement actual verification
        // For now, just logging
        LoggerUtil.info("Forgot password link verification - to be implemented");
    }

    @When("I click the forgot password link")
    public void iClickTheForgotPasswordLink() {
        initializePageObjects();
        LoggerUtil.logTestStep("Clicking forgot password link");

        if (platformType.isAndroid()) {
            loginPageAndroid.clickForgotPassword();
        } else {
            loginPageIOS.clickForgotPassword();
        }
    }

    @Then("I should be on the forgot password screen")
    public void iShouldBeOnTheForgotPasswordScreen() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying forgot password screen is displayed");

        // Note: This is a placeholder - you would implement actual verification
        LoggerUtil.info("Forgot password screen verification - to be implemented");
    }

    @Then("I should see {string}")
    public void iShouldSee(String expectedResult) {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying expected result: " + expectedResult);

        if (expectedResult.equalsIgnoreCase("home screen")) {
            // Verify home screen (will be implemented in HomeSteps)
            LoggerUtil.info("Home screen verification - handled by HomeSteps");
        } else if (expectedResult.equalsIgnoreCase("error message")) {
            boolean isErrorDisplayed = platformType.isAndroid()
                    ? loginPageAndroid.isErrorMessageDisplayed()
                    : loginPageIOS.isErrorMessageDisplayed();

            Assert.assertTrue(isErrorDisplayed, "Error message is not displayed");
            LoggerUtil.info("Error message verified successfully");
        }
    }
}
