package com.appium.test.stepdefinitions;

import com.appium.framework.config.DriverFactory;
import com.appium.framework.pages.ios.TestAppMainPage_iOS;
import com.appium.framework.utils.LoggerUtil;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step Definitions for TestApp iOS Native Application
 * Implements Cucumber steps for TestApp feature scenarios
 */
public class TestAppSteps {

    private TestAppMainPage_iOS testAppMainPage;

    /**
     * Initialize the TestApp main page
     */
    private void initializeTestAppPage() {
        if (testAppMainPage == null) {
            testAppMainPage = new TestAppMainPage_iOS(DriverFactory.getDriver());
        }
    }

    /**
     * Launch the TestApp iOS application
     */
    @Given("I launch the TestApp iOS application")
    public void iLaunchTheTestAppIOSApplication() {
        LoggerUtil.logTestStep("Launching TestApp iOS application");
        initializeTestAppPage();
        // App is launched automatically by Appium when driver is initialized
        LoggerUtil.info("TestApp launched successfully");
    }

    /**
     * Verify main screen is displayed
     */
    @Then("I should see the main screen of TestApp")
    public void iShouldSeeTheMainScreenOfTestApp() {
        LoggerUtil.logTestStep("Verifying main screen of TestApp is displayed");
        initializeTestAppPage();
        Assert.assertTrue(testAppMainPage.isMainScreenDisplayed(),
                "TestApp main screen should be displayed");
        LoggerUtil.info("TestApp main screen verified successfully");
    }

    /**
     * Enter text in the first text field
     *
     * @param text Text to enter
     */
    @When("I enter text {string} in the first text field")
    public void iEnterTextInTheFirstTextField(String text) {
        LoggerUtil.logTestStep("Entering text in first text field: " + text);
        initializeTestAppPage();
        testAppMainPage.enterTextInFirstField(text);
    }

    /**
     * Verify text is displayed in the field
     *
     * @param expectedText Expected text
     */
    @Then("the text {string} should be displayed in the field")
    public void theTextShouldBeDisplayedInTheField(String expectedText) {
        LoggerUtil.logTestStep("Verifying text in field: " + expectedText);
        initializeTestAppPage();
        String actualText = testAppMainPage.getTextFromFirstField();
        Assert.assertEquals(actualText, expectedText,
                "Text in field should match expected text");
        LoggerUtil.info("Text verification successful: " + actualText);
    }

    /**
     * Enter first number
     *
     * @param number First number
     */
    @When("I enter {string} in the first number field")
    public void iEnterInTheFirstNumberField(String number) {
        LoggerUtil.logTestStep("Entering first number: " + number);
        initializeTestAppPage();
        testAppMainPage.enterFirstNumber(number);
    }

    /**
     * Enter second number
     *
     * @param number Second number
     */
    @And("I enter {string} in the second number field")
    public void iEnterInTheSecondNumberField(String number) {
        LoggerUtil.logTestStep("Entering second number: " + number);
        initializeTestAppPage();
        testAppMainPage.enterSecondNumber(number);
    }

    /**
     * Tap the compute sum button
     */
    @And("I tap the compute sum button")
    public void iTapTheComputeSumButton() {
        LoggerUtil.logTestStep("Tapping compute sum button");
        initializeTestAppPage();
        testAppMainPage.tapComputeSumButton();
    }

    /**
     * Verify the result is displayed
     *
     * @param expectedResult Expected result
     */
    @Then("I should see the result {string} displayed")
    public void iShouldSeeTheResultDisplayed(String expectedResult) {
        LoggerUtil.logTestStep("Verifying result: " + expectedResult);
        initializeTestAppPage();
        String actualResult = testAppMainPage.getComputeResult();
        Assert.assertEquals(actualResult, expectedResult,
                "Computed result should match expected result");
        LoggerUtil.info("Result verification successful: " + actualResult);
    }

    /**
     * Tap the show alert button
     */
    @When("I tap on the show alert button")
    public void iTapOnTheShowAlertButton() {
        LoggerUtil.logTestStep("Tapping show alert button");
        initializeTestAppPage();
        testAppMainPage.tapShowAlertButton();
    }

    /**
     * Verify alert dialog is displayed
     */
    @Then("I should see an alert dialog")
    public void iShouldSeeAnAlertDialog() {
        LoggerUtil.logTestStep("Verifying alert dialog is displayed");
        initializeTestAppPage();
        Assert.assertTrue(testAppMainPage.isAlertDisplayed(),
                "Alert dialog should be displayed");
        LoggerUtil.info("Alert dialog verified successfully");
    }

    /**
     * Dismiss the alert
     */
    @When("I dismiss the alert")
    public void iDismissTheAlert() {
        LoggerUtil.logTestStep("Dismissing alert");
        initializeTestAppPage();
        testAppMainPage.dismissAlert();
    }

    /**
     * Verify alert is closed
     */
    @Then("the alert should be closed")
    public void theAlertShouldBeClosed() {
        LoggerUtil.logTestStep("Verifying alert is closed");
        initializeTestAppPage();
        // Wait a moment for alert to dismiss
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertFalse(testAppMainPage.isAlertDisplayed(),
                "Alert should be closed");
        LoggerUtil.info("Alert closed successfully");
    }

    /**
     * Navigate to the next screen
     */
    @When("I navigate to the next screen")
    public void iNavigateToTheNextScreen() {
        LoggerUtil.logTestStep("Navigating to next screen");
        initializeTestAppPage();
        testAppMainPage.navigateToNextScreen();
    }

    /**
     * Verify on the second screen
     */
    @Then("I should be on the second screen")
    public void iShouldBeOnTheSecondScreen() {
        LoggerUtil.logTestStep("Verifying second screen");
        initializeTestAppPage();
        // Add verification logic for second screen if needed
        Assert.assertTrue(testAppMainPage.isBackButtonDisplayed(),
                "Back button should be displayed on second screen");
        LoggerUtil.info("Second screen verified successfully");
    }

    /**
     * Navigate back
     */
    @When("I navigate back")
    public void iNavigateBack() {
        LoggerUtil.logTestStep("Navigating back");
        initializeTestAppPage();
        testAppMainPage.navigateBack();
    }

    /**
     * Verify back on main screen
     */
    @Then("I should be back on the main screen")
    public void iShouldBeBackOnTheMainScreen() {
        LoggerUtil.logTestStep("Verifying back on main screen");
        initializeTestAppPage();
        Assert.assertTrue(testAppMainPage.isMainScreenDisplayed(),
                "Should be back on the main screen");
        LoggerUtil.info("Back on main screen verified successfully");
    }
}
