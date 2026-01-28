package com.appium.framework.pages.ios;

import com.appium.framework.pages.BasePage;
import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Page Object for iOS Login Screen
 * Demonstrates various iOS locator strategies
 */
public class LoginPage_iOS extends BasePage {

    /**
     * Locator Strategy Examples for iOS:
     * - @iOSXCUITFindBy(id = "...")              : Accessibility ID
     * - @iOSXCUITFindBy(accessibility = "...")   : Accessibility ID (same as id)
     * - @iOSXCUITFindBy(xpath = "...")           : XPath
     * - @iOSXCUITFindBy(iOSClassChain = "...")   : iOS Class Chain
     * - @iOSXCUITFindBy(iOSNsPredicate = "...")  : iOS Predicate String
     */

    // Example using Accessibility ID
    @iOSXCUITFindBy(accessibility = "username_field")
    private WebElement usernameField;

    // Example using Accessibility ID
    @iOSXCUITFindBy(id = "password_field")
    private WebElement passwordField;

    // Example using XPath
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Login']")
    private WebElement loginButton;

    // Example using iOS Class Chain
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == 'Forgot Password?'`]")
    private WebElement forgotPasswordLink;

    // Example using iOS Predicate String
    @iOSXCUITFindBy(iOSNsPredicate = "label == 'Welcome' AND type == 'XCUIElementTypeStaticText'")
    private WebElement welcomeMessage;

    // Error message element
    @iOSXCUITFindBy(accessibility = "error_message")
    private WebElement errorMessage;

    /**
     * Constructor
     *
     * @param driver AppiumDriver instance
     */
    public LoginPage_iOS(AppiumDriver driver) {
        super(driver);
        LoggerUtil.info("LoginPage_iOS initialized");
    }

    /**
     * Enter username
     *
     * @param username Username to enter
     */
    public void enterUsername(String username) {
        sendKeys(usernameField, username, "Username Field");
    }

    /**
     * Enter password
     *
     * @param password Password to enter
     */
    public void enterPassword(String password) {
        sendKeys(passwordField, password, "Password Field");
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        click(loginButton, "Login Button");
    }

    /**
     * Perform complete login action
     *
     * @param username Username
     * @param password Password
     */
    public void login(String username, String password) {
        LoggerUtil.logTestStep("Performing login with username: " + username);
        enterUsername(username);
        enterPassword(password);
        hideKeyboard();
        clickLoginButton();
    }

    /**
     * Click forgot password link
     */
    public void clickForgotPassword() {
        click(forgotPasswordLink, "Forgot Password Link");
    }

    /**
     * Verify welcome message is displayed
     *
     * @return true if welcome message is displayed
     */
    public boolean isWelcomeMessageDisplayed() {
        return isElementDisplayed(welcomeMessage, "Welcome Message");
    }

    /**
     * Get welcome message text
     *
     * @return Welcome message text
     */
    public String getWelcomeMessageText() {
        return getText(welcomeMessage, "Welcome Message");
    }

    /**
     * Verify error message is displayed
     *
     * @return true if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage, "Error Message");
    }

    /**
     * Get error message text
     *
     * @return Error message text
     */
    public String getErrorMessageText() {
        return getText(errorMessage, "Error Message");
    }

    /**
     * Verify username field is displayed
     *
     * @return true if username field is displayed
     */
    public boolean isUsernameFieldDisplayed() {
        return isElementDisplayed(usernameField, "Username Field");
    }

    /**
     * Verify password field is displayed
     *
     * @return true if password field is displayed
     */
    public boolean isPasswordFieldDisplayed() {
        return isElementDisplayed(passwordField, "Password Field");
    }

    /**
     * Verify login button is displayed
     *
     * @return true if login button is displayed
     */
    public boolean isLoginButtonDisplayed() {
        return isElementDisplayed(loginButton, "Login Button");
    }

    /**
     * Verify login button is enabled
     *
     * @return true if login button is enabled
     */
    public boolean isLoginButtonEnabled() {
        return isElementEnabled(loginButton, "Login Button");
    }
}
