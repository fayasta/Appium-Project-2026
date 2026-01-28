package com.appium.framework.pages.web;

import com.appium.framework.pages.BasePage;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for SauceDemo Login Page
 * Works for both Android Chrome and iOS Safari browser testing
 */
public class SauceDemoLoginPage extends BasePage {

    // Locators using standard Selenium @FindBy (works for web elements)
    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(id = "inventory_container")
    private WebElement productsContainer;

    @FindBy(css = ".error-message-container")
    private WebElement errorMessage;

    /**
     * Constructor
     *
     * @param driver AppiumDriver instance
     */
    public SauceDemoLoginPage(AppiumDriver driver) {
        super(driver);
    }

    /**
     * Navigate to SauceDemo website
     * Automatically switches to WEBVIEW context for browser testing
     *
     * @param url Website URL
     */
    public void navigateToUrl(String url) {
        driver.get(url);

        // Give Safari/Chrome time to start loading the page
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // CRITICAL: Switch to WEBVIEW context for browser testing
        // This allows Appium to find HTML elements (id, xpath, css, etc.)
        // Will wait up to 30 seconds for WEBVIEW context to appear
        boolean switched = switchToWebContext();
        if (!switched) {
            throw new RuntimeException("Failed to switch to WEBVIEW context. Cannot interact with web elements.");
        }

        waitForElementToBeVisible(usernameField);
    }

    /**
     * Enter username in the username field
     *
     * @param username Username to enter
     */
    public void enterUsername(String username) {
        sendKeys(usernameField, username, "Username Field");
    }

    /**
     * Enter password in the password field
     *
     * @param password Password to enter
     */
    public void enterPassword(String password) {
        sendKeys(passwordField, password, "Password Field");
    }

    /**
     * Click the login button
     */
    public void clickLoginButton() {
        click(loginButton, "Login Button");
    }

    /**
     * Check if products page is displayed (after successful login)
     *
     * @return true if products page is displayed, false otherwise
     */
    public boolean isProductsPageDisplayed() {
        return isElementDisplayed(productsContainer, "Products Container");
    }

    /**
     * Check if error message is displayed (after failed login)
     *
     * @return true if error message is displayed, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage, "Error Message");
    }

    /**
     * Get error message text
     *
     * @return Error message text
     */
    public String getErrorMessage() {
        return getText(errorMessage, "Error Message");
    }

    /**
     * Complete login flow
     * Automatically dismisses Safari "Save Password" prompt if it appears
     *
     * @param username Username
     * @param password Password
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();

        // Safari may show "Save Password" prompt after login
        // This is a native iOS dialog - need to dismiss it
        dismissSafariSavePasswordPrompt();
    }
}
