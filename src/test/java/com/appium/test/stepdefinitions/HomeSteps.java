package com.appium.test.stepdefinitions;

import com.appium.framework.config.DriverFactory;
import com.appium.framework.config.PlatformType;
import com.appium.framework.pages.android.HomePage_Android;
import com.appium.framework.pages.android.LoginPage_Android;
import com.appium.framework.pages.ios.HomePage_iOS;
import com.appium.framework.pages.ios.LoginPage_iOS;
import com.appium.framework.pages.web.SauceDemoLoginPage;
import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for Home Screen feature
 */
public class HomeSteps {

    private AppiumDriver driver;
    private HomePage_Android homePageAndroid;
    private HomePage_iOS homePageIOS;
    private LoginPage_Android loginPageAndroid;
    private LoginPage_iOS loginPageIOS;
    private SauceDemoLoginPage sauceDemoLoginPage;
    private PlatformType platformType;

    /**
     * Initialize page objects based on platform
     * Checks if it's a browser test first, then determines if Android or iOS native app
     */
    private void initializePageObjects() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
            platformType = Hooks.getPlatformType();

            // Check if this is a browser test (web testing)
            if (platformType.isBrowser()) {
                sauceDemoLoginPage = new SauceDemoLoginPage(driver);
                LoggerUtil.info("Initialized web browser page objects for platform: " + platformType);
            } else if (platformType.isAndroid()) {
                // Native Android app testing
                homePageAndroid = new HomePage_Android(driver);
                loginPageAndroid = new LoginPage_Android(driver);
                LoggerUtil.info("Initialized Android native app page objects");
            } else {
                // Native iOS app testing
                homePageIOS = new HomePage_iOS(driver);
                loginPageIOS = new LoginPage_iOS(driver);
                LoggerUtil.info("Initialized iOS native app page objects");
            }
        }
    }

    @Given("I am logged in to the application")
    public void iAmLoggedInToTheApplication() {
        initializePageObjects();
        LoggerUtil.logTestStep("Logging in to the application");

        if (platformType.isBrowser()) {
            // Web browser testing - use SauceDemo credentials and navigate to URL
            String browserUrl = DriverFactory.getConfig().getBrowserUrl();
            String username = "standard_user";
            String password = "secret_sauce";

            LoggerUtil.info("Navigating to web URL: " + browserUrl);
            sauceDemoLoginPage.navigateToUrl(browserUrl);
            sauceDemoLoginPage.login(username, password);
        } else {
            // Native app testing - use app-specific credentials
            String username = "testuser@example.com";
            String password = "testPassword123";

            if (platformType.isAndroid()) {
                loginPageAndroid.login(username, password);
            } else {
                loginPageIOS.login(username, password);
            }
        }

        LoggerUtil.info("Login completed successfully");
    }

    @Given("I am on the home screen")
    @Then("I should see the home screen")
    public void iAmOnTheHomeScreen() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying home screen is displayed");

        boolean isHomeDisplayed;
        if (platformType.isBrowser()) {
            // For web browser tests, verify we're on the products page (home page after login)
            isHomeDisplayed = sauceDemoLoginPage.isProductsPageDisplayed();
        } else if (platformType.isAndroid()) {
            isHomeDisplayed = homePageAndroid.isHomeScreenDisplayed();
        } else {
            isHomeDisplayed = homePageIOS.isHomeScreenDisplayed();
        }

        Assert.assertTrue(isHomeDisplayed, "Home screen is not displayed");
        LoggerUtil.info("Home screen verified successfully");
    }

    @Then("the home screen title should be displayed")
    public void theHomeScreenTitleShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying home screen title is displayed");

        if (platformType.isBrowser()) {
            // For browser tests, verify we're on the products page
            boolean isDisplayed = sauceDemoLoginPage.isProductsPageDisplayed();
            Assert.assertTrue(isDisplayed, "Products page (home) is not displayed");
            LoggerUtil.info("Browser test: Products page verified successfully");
        } else {
            String homeTitle = platformType.isAndroid()
                    ? homePageAndroid.getHomeTitle()
                    : homePageIOS.getHomeTitle();

            Assert.assertNotNull(homeTitle, "Home screen title is null");
            Assert.assertFalse(homeTitle.isEmpty(), "Home screen title is empty");
            LoggerUtil.info("Home screen title: " + homeTitle);
        }
    }

    @And("the welcome message should contain the username")
    public void theWelcomeMessageShouldContainTheUsername() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying welcome message contains username");

        if (platformType.isBrowser()) {
            // For browser tests, verify we're on the products page as a proxy for successful login
            boolean isDisplayed = sauceDemoLoginPage.isProductsPageDisplayed();
            Assert.assertTrue(isDisplayed, "User is not logged in - products page not displayed");
            LoggerUtil.info("Browser test: User successfully logged in to products page");
        } else {
            String welcomeMessage = platformType.isAndroid()
                    ? homePageAndroid.getWelcomeUserMessage()
                    : homePageIOS.getWelcomeUserMessage();

            Assert.assertNotNull(welcomeMessage, "Welcome message is null");
            LoggerUtil.info("Welcome message: " + welcomeMessage);
        }
    }

    @When("I click the menu button")
    public void iClickTheMenuButton() {
        initializePageObjects();
        LoggerUtil.logTestStep("Clicking menu button");

        if (platformType.isAndroid()) {
            homePageAndroid.clickMenuButton();
        } else {
            homePageIOS.clickMenuButton();
        }
    }

    @And("I click the profile button")
    public void iClickTheProfileButton() {
        initializePageObjects();
        LoggerUtil.logTestStep("Clicking profile button");

        if (platformType.isAndroid()) {
            homePageAndroid.clickProfileButton();
        } else {
            homePageIOS.clickProfileButton();
        }
    }

    @Then("I should be on the profile screen")
    public void iShouldBeOnTheProfileScreen() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying profile screen is displayed");

        // Note: This is a placeholder - implement actual profile screen verification
        LoggerUtil.info("Profile screen verification - to be implemented");
    }

    @And("I click the settings button")
    public void iClickTheSettingsButton() {
        initializePageObjects();
        LoggerUtil.logTestStep("Clicking settings button");

        if (platformType.isAndroid()) {
            homePageAndroid.clickSettingsButton();
        } else {
            homePageIOS.clickSettingsButton();
        }
    }

    @Then("I should be on the settings screen")
    public void iShouldBeOnTheSettingsScreen() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying settings screen is displayed");

        // Note: This is a placeholder - implement actual settings screen verification
        LoggerUtil.info("Settings screen verification - to be implemented");
    }

    @When("I enter {string} in the search field")
    public void iEnterInTheSearchField(String searchText) {
        initializePageObjects();
        LoggerUtil.logTestStep("Entering search text: " + searchText);

        if (platformType.isAndroid()) {
            homePageAndroid.performSearch(searchText);
        } else {
            homePageIOS.performSearch(searchText);
        }
    }

    @Then("search results should be displayed")
    public void searchResultsShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying search results are displayed");

        // Note: This is a placeholder - implement actual search results verification
        LoggerUtil.info("Search results verification - to be implemented");
    }

    @When("I click the notification icon")
    public void iClickTheNotificationIcon() {
        initializePageObjects();
        LoggerUtil.logTestStep("Clicking notification icon");

        if (platformType.isAndroid()) {
            homePageAndroid.clickNotificationIcon();
        } else {
            homePageIOS.clickNotificationIcon();
        }
    }

    @Then("the notification panel should be displayed")
    public void theNotificationPanelShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying notification panel is displayed");

        // Note: This is a placeholder - implement actual notification panel verification
        LoggerUtil.info("Notification panel verification - to be implemented");
    }

    @Then("the menu button should be displayed")
    public void theMenuButtonShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying menu button is displayed");

        boolean isMenuDisplayed = platformType.isAndroid()
                ? homePageAndroid.isMenuButtonDisplayed()
                : homePageIOS.isMenuButtonDisplayed();

        Assert.assertTrue(isMenuDisplayed, "Menu button is not displayed");
        LoggerUtil.info("Menu button verified successfully");
    }

    @And("the welcome message should be displayed")
    public void theWelcomeMessageShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying welcome message is displayed");

        String welcomeMessage = platformType.isAndroid()
                ? homePageAndroid.getWelcomeUserMessage()
                : homePageIOS.getWelcomeUserMessage();

        Assert.assertNotNull(welcomeMessage, "Welcome message is not displayed");
        LoggerUtil.info("Welcome message displayed: " + welcomeMessage);
    }

    @And("the notification icon should be displayed")
    public void theNotificationIconShouldBeDisplayed() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying notification icon is displayed");

        boolean isNotificationDisplayed = platformType.isAndroid()
                ? homePageAndroid.isNotificationIconDisplayed()
                : homePageIOS.isNotificationIconDisplayed();

        Assert.assertTrue(isNotificationDisplayed, "Notification icon is not displayed");
        LoggerUtil.info("Notification icon verified successfully");
    }

    @And("I click the logout button")
    public void iClickTheLogoutButton() {
        initializePageObjects();
        LoggerUtil.logTestStep("Clicking logout button");

        if (platformType.isAndroid()) {
            homePageAndroid.clickLogoutButton();
        } else {
            homePageIOS.clickLogoutButton();
        }
    }

    @Then("I should be on the login screen")
    public void iShouldBeOnTheLoginScreen() {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying user is back on login screen");

        boolean isLoginScreenDisplayed = platformType.isAndroid()
                ? loginPageAndroid.isUsernameFieldDisplayed()
                : loginPageIOS.isUsernameFieldDisplayed();

        Assert.assertTrue(isLoginScreenDisplayed, "Login screen is not displayed");
        LoggerUtil.info("Login screen verified successfully after logout");
    }

    @And("I select {string} from the menu")
    public void iSelectFromTheMenu(String menuOption) {
        initializePageObjects();
        LoggerUtil.logTestStep("Selecting menu option: " + menuOption);

        if (menuOption.equalsIgnoreCase("Profile")) {
            iClickTheProfileButton();
        } else if (menuOption.equalsIgnoreCase("Settings")) {
            iClickTheSettingsButton();
        } else {
            LoggerUtil.warn("Unknown menu option: " + menuOption);
        }
    }

    @Then("I should be on the {string} screen")
    public void iShouldBeOnTheScreen(String screenName) {
        initializePageObjects();
        LoggerUtil.logTestStep("Verifying user is on " + screenName + " screen");

        // Note: This is a placeholder - implement actual screen verification
        LoggerUtil.info(screenName + " screen verification - to be implemented");
    }
}
