package com.appium.framework.pages.ios;

import com.appium.framework.pages.BasePage;
import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Page Object for iOS TestApp Main Screen
 * Represents the primary interface of the TestApp iOS application
 */
public class TestAppMainPage_iOS extends BasePage {

    /**
     * Locators for TestApp Main Screen Elements
     * Using various iOS locator strategies for demonstration
     */

    // Text input fields
    @iOSXCUITFindBy(accessibility = "IntegerA")
    private WebElement firstTextField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='TextField1']")
    private WebElement firstTextFieldXPath;

    @iOSXCUITFindBy(accessibility = "IntegerA")
    private WebElement firstNumberField;

    @iOSXCUITFindBy(accessibility = "IntegerB")
    private WebElement secondNumberField;

    // Buttons
    @iOSXCUITFindBy(accessibility = "ComputeSumButton")
    private WebElement computeSumButton;

    @iOSXCUITFindBy(accessibility = "show alert")
    private WebElement showAlertButton;

    // Result labels
    @iOSXCUITFindBy(accessibility = "Answer")
    private WebElement answerLabel;

    // Alert elements
    @iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeAlert'")
    private WebElement alertDialog;

    @iOSXCUITFindBy(accessibility = "OK")
    private WebElement alertOKButton;

    // Navigation elements
    @iOSXCUITFindBy(accessibility = "Next")
    private WebElement nextButton;

    @iOSXCUITFindBy(accessibility = "Back")
    private WebElement backButton;

    /**
     * Constructor
     *
     * @param driver AppiumDriver instance
     */
    public TestAppMainPage_iOS(AppiumDriver driver) {
        super(driver);
        LoggerUtil.info("TestAppMainPage_iOS initialized");
    }

    /**
     * Verify main screen is displayed
     *
     * @return true if main screen is displayed
     */
    public boolean isMainScreenDisplayed() {
        LoggerUtil.logTestStep("Verifying TestApp main screen is displayed");
        return isElementDisplayed(firstTextField, "First Text Field");
    }

    /**
     * Enter text in the first text field
     *
     * @param text Text to enter
     */
    public void enterTextInFirstField(String text) {
        LoggerUtil.logTestStep("Entering text in first field: " + text);
        sendKeys(firstTextField, text, "First Text Field");
    }

    /**
     * Get text from the first text field
     *
     * @return Text from the first field
     */
    public String getTextFromFirstField() {
        LoggerUtil.logTestStep("Getting text from first field");
        return getText(firstTextField, "First Text Field");
    }

    /**
     * Enter first number for computation
     *
     * @param number First number
     */
    public void enterFirstNumber(String number) {
        LoggerUtil.logTestStep("Entering first number: " + number);
        sendKeys(firstNumberField, number, "First Number Field");
    }

    /**
     * Enter second number for computation
     *
     * @param number Second number
     */
    public void enterSecondNumber(String number) {
        LoggerUtil.logTestStep("Entering second number: " + number);
        sendKeys(secondNumberField, number, "Second Number Field");
    }

    /**
     * Tap the compute sum button
     */
    public void tapComputeSumButton() {
        LoggerUtil.logTestStep("Tapping compute sum button");
        hideKeyboard();
        click(computeSumButton, "Compute Sum Button");
    }

    /**
     * Get the result from the answer label
     *
     * @return Result text
     */
    public String getComputeResult() {
        LoggerUtil.logTestStep("Getting compute result");
        return getText(answerLabel, "Answer Label");
    }

    /**
     * Compute sum of two numbers
     *
     * @param firstNumber  First number
     * @param secondNumber Second number
     * @return Result of the computation
     */
    public String computeSum(String firstNumber, String secondNumber) {
        LoggerUtil.logTestStep("Computing sum of " + firstNumber + " + " + secondNumber);
        enterFirstNumber(firstNumber);
        enterSecondNumber(secondNumber);
        tapComputeSumButton();
        return getComputeResult();
    }

    /**
     * Tap the show alert button
     */
    public void tapShowAlertButton() {
        LoggerUtil.logTestStep("Tapping show alert button");
        click(showAlertButton, "Show Alert Button");
    }

    /**
     * Verify if alert is displayed
     *
     * @return true if alert is displayed
     */
    public boolean isAlertDisplayed() {
        LoggerUtil.logTestStep("Verifying if alert is displayed");
        return isElementDisplayed(alertDialog, "Alert Dialog");
    }

    /**
     * Dismiss the alert by tapping OK
     */
    public void dismissAlert() {
        LoggerUtil.logTestStep("Dismissing alert");
        click(alertOKButton, "Alert OK Button");
    }

    /**
     * Navigate to the next screen
     */
    public void navigateToNextScreen() {
        LoggerUtil.logTestStep("Navigating to next screen");
        click(nextButton, "Next Button");
    }

    /**
     * Navigate back to the previous screen
     */
    public void navigateBack() {
        LoggerUtil.logTestStep("Navigating back");
        click(backButton, "Back Button");
    }

    /**
     * Verify if next button is displayed
     *
     * @return true if next button is displayed
     */
    public boolean isNextButtonDisplayed() {
        return isElementDisplayed(nextButton, "Next Button");
    }

    /**
     * Verify if back button is displayed
     *
     * @return true if back button is displayed
     */
    public boolean isBackButtonDisplayed() {
        return isElementDisplayed(backButton, "Back Button");
    }

    /**
     * Verify text field is enabled
     *
     * @return true if text field is enabled
     */
    public boolean isFirstTextFieldEnabled() {
        return isElementEnabled(firstTextField, "First Text Field");
    }

    /**
     * Clear the first text field
     */
    public void clearFirstTextField() {
        LoggerUtil.logTestStep("Clearing first text field");
        waitForElementToBeVisible(firstTextField);
        firstTextField.clear();
        LoggerUtil.info("Cleared First Text Field");
    }
}
