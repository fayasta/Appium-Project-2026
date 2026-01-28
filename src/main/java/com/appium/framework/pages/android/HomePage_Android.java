package com.appium.framework.pages.android;

import com.appium.framework.pages.BasePage;
import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Android Home Screen
 */
public class HomePage_Android extends BasePage {

    // Home screen title
    @AndroidFindBy(id = "com.example.app:id/home_title")
    private WebElement homeTitle;

    // Welcome message with user name
    @AndroidFindBy(id = "com.example.app:id/welcome_user")
    private WebElement welcomeUserMessage;

    // Menu button
    @AndroidFindBy(accessibility = "menu_button")
    private WebElement menuButton;

    // Profile button
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Profile']")
    private WebElement profileButton;

    // Settings button
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Settings\")")
    private WebElement settingsButton;

    // Logout button
    @AndroidFindBy(id = "com.example.app:id/logout_button")
    private WebElement logoutButton;

    // Search field
    @AndroidFindBy(accessibility = "search_field")
    private WebElement searchField;

    // Notification icon
    @AndroidFindBy(id = "com.example.app:id/notification_icon")
    private WebElement notificationIcon;

    /**
     * Constructor
     *
     * @param driver AppiumDriver instance
     */
    public HomePage_Android(AppiumDriver driver) {
        super(driver);
        LoggerUtil.info("HomePage_Android initialized");
    }

    /**
     * Verify home screen is displayed
     *
     * @return true if home screen is displayed
     */
    public boolean isHomeScreenDisplayed() {
        return isElementDisplayed(homeTitle, "Home Title");
    }

    /**
     * Get home title text
     *
     * @return Home title text
     */
    public String getHomeTitle() {
        return getText(homeTitle, "Home Title");
    }

    /**
     * Get welcome user message
     *
     * @return Welcome message text
     */
    public String getWelcomeUserMessage() {
        return getText(welcomeUserMessage, "Welcome User Message");
    }

    /**
     * Verify welcome message contains username
     *
     * @param username Expected username
     * @return true if welcome message contains username
     */
    public boolean verifyWelcomeMessageContainsUsername(String username) {
        return verifyElementTextContains(welcomeUserMessage, username, "Welcome User Message");
    }

    /**
     * Click menu button
     */
    public void clickMenuButton() {
        click(menuButton, "Menu Button");
    }

    /**
     * Click profile button
     */
    public void clickProfileButton() {
        click(profileButton, "Profile Button");
    }

    /**
     * Click settings button
     */
    public void clickSettingsButton() {
        click(settingsButton, "Settings Button");
    }

    /**
     * Click logout button
     */
    public void clickLogoutButton() {
        click(logoutButton, "Logout Button");
    }

    /**
     * Perform search
     *
     * @param searchText Text to search for
     */
    public void performSearch(String searchText) {
        LoggerUtil.logTestStep("Searching for: " + searchText);
        sendKeys(searchField, searchText, "Search Field");
        hideKeyboard();
    }

    /**
     * Click notification icon
     */
    public void clickNotificationIcon() {
        click(notificationIcon, "Notification Icon");
    }

    /**
     * Verify notification icon is displayed
     *
     * @return true if notification icon is displayed
     */
    public boolean isNotificationIconDisplayed() {
        return isElementDisplayed(notificationIcon, "Notification Icon");
    }

    /**
     * Verify menu button is displayed
     *
     * @return true if menu button is displayed
     */
    public boolean isMenuButtonDisplayed() {
        return isElementDisplayed(menuButton, "Menu Button");
    }

    /**
     * Navigate to profile
     */
    public void navigateToProfile() {
        LoggerUtil.logTestStep("Navigating to Profile");
        clickMenuButton();
        clickProfileButton();
    }

    /**
     * Navigate to settings
     */
    public void navigateToSettings() {
        LoggerUtil.logTestStep("Navigating to Settings");
        clickMenuButton();
        clickSettingsButton();
    }

    /**
     * Perform logout
     */
    public void logout() {
        LoggerUtil.logTestStep("Performing logout");
        clickMenuButton();
        clickLogoutButton();
    }
}
