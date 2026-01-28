package com.appium.framework.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;

/**
 * Utility class for various wait strategies in mobile automation
 */
public class WaitHelper {

    private final AppiumDriver driver;
    private final int defaultTimeoutInSeconds;

    /**
     * Constructor to initialize WaitHelper
     *
     * @param driver                 AppiumDriver instance
     * @param defaultTimeoutInSeconds Default timeout in seconds
     */
    public WaitHelper(AppiumDriver driver, int defaultTimeoutInSeconds) {
        this.driver = driver;
        this.defaultTimeoutInSeconds = defaultTimeoutInSeconds;
    }

    /**
     * Wait for element to be visible
     *
     * @param element WebElement to wait for
     * @return WebElement once visible
     */
    public WebElement waitForElementToBeVisible(WebElement element) {
        return waitForElementToBeVisible(element, defaultTimeoutInSeconds);
    }

    /**
     * Wait for element to be visible with custom timeout
     *
     * @param element        WebElement to wait for
     * @param timeoutSeconds Custom timeout in seconds
     * @return WebElement once visible
     */
    public WebElement waitForElementToBeVisible(WebElement element, int timeoutSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            LoggerUtil.debug("Waiting for element to be visible with timeout: {} seconds", timeoutSeconds);
            return wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            LoggerUtil.error("Element not visible within timeout: {} seconds", timeoutSeconds);
            throw e;
        }
    }

    /**
     * Wait for element to be clickable
     *
     * @param element WebElement to wait for
     * @return WebElement once clickable
     */
    public WebElement waitForElementToBeClickable(WebElement element) {
        return waitForElementToBeClickable(element, defaultTimeoutInSeconds);
    }

    /**
     * Wait for element to be clickable with custom timeout
     *
     * @param element        WebElement to wait for
     * @param timeoutSeconds Custom timeout in seconds
     * @return WebElement once clickable
     */
    public WebElement waitForElementToBeClickable(WebElement element, int timeoutSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            LoggerUtil.debug("Waiting for element to be clickable with timeout: {} seconds", timeoutSeconds);
            return wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception e) {
            LoggerUtil.error("Element not clickable within timeout: {} seconds", timeoutSeconds);
            throw e;
        }
    }

    /**
     * Wait for element to be present (exists in DOM but may not be visible)
     *
     * @param element WebElement to wait for
     * @return true if element is present
     */
    public boolean waitForElementToBePresent(WebElement element) {
        return waitForElementToBePresent(element, defaultTimeoutInSeconds);
    }

    /**
     * Wait for element to be present with custom timeout
     *
     * @param element        WebElement to wait for
     * @param timeoutSeconds Custom timeout in seconds
     * @return true if element is present
     */
    public boolean waitForElementToBePresent(WebElement element, int timeoutSeconds) {
        try {
            FluentWait<AppiumDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutSeconds))
                    .pollingEvery(Duration.ofMillis(500))
                    .ignoring(NoSuchElementException.class);

            wait.until(driver -> element != null);
            LoggerUtil.debug("Element is present");
            return true;
        } catch (Exception e) {
            LoggerUtil.warn("Element not present within timeout: {} seconds", timeoutSeconds);
            return false;
        }
    }

    /**
     * Wait for element to be invisible/disappear
     *
     * @param element WebElement to wait for
     * @return true if element is invisible
     */
    public boolean waitForElementToBeInvisible(WebElement element) {
        return waitForElementToBeInvisible(element, defaultTimeoutInSeconds);
    }

    /**
     * Wait for element to be invisible with custom timeout
     *
     * @param element        WebElement to wait for
     * @param timeoutSeconds Custom timeout in seconds
     * @return true if element is invisible
     */
    public boolean waitForElementToBeInvisible(WebElement element, int timeoutSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            LoggerUtil.debug("Waiting for element to be invisible with timeout: {} seconds", timeoutSeconds);
            return wait.until(ExpectedConditions.invisibilityOf(element));
        } catch (Exception e) {
            LoggerUtil.warn("Element still visible after timeout: {} seconds", timeoutSeconds);
            return false;
        }
    }

    /**
     * Fluent wait with custom condition
     *
     * @param condition      Custom condition function
     * @param timeoutSeconds Timeout in seconds
     * @param pollingMillis  Polling interval in milliseconds
     * @param <T>            Return type
     * @return Result of the condition
     */
    public <T> T fluentWait(Function<AppiumDriver, T> condition, int timeoutSeconds, long pollingMillis) {
        FluentWait<AppiumDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class);

        LoggerUtil.debug("Applying fluent wait with timeout: {} seconds, polling: {} ms", timeoutSeconds, pollingMillis);
        return wait.until(condition);
    }

    /**
     * Hard wait (not recommended, use only when necessary)
     *
     * @param milliseconds Milliseconds to wait
     */
    public void hardWait(long milliseconds) {
        try {
            LoggerUtil.debug("Hard wait for {} milliseconds", milliseconds);
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            LoggerUtil.error("Hard wait interrupted", e);
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Wait for element text to contain specific text
     *
     * @param element      WebElement to check
     * @param expectedText Text to wait for
     * @return true if text is present
     */
    public boolean waitForTextToBePresentInElement(WebElement element, String expectedText) {
        return waitForTextToBePresentInElement(element, expectedText, defaultTimeoutInSeconds);
    }

    /**
     * Wait for element text to contain specific text with custom timeout
     *
     * @param element        WebElement to check
     * @param expectedText   Text to wait for
     * @param timeoutSeconds Custom timeout in seconds
     * @return true if text is present
     */
    public boolean waitForTextToBePresentInElement(WebElement element, String expectedText, int timeoutSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            LoggerUtil.debug("Waiting for text '{}' to be present in element", expectedText);
            return wait.until(ExpectedConditions.textToBePresentInElement(element, expectedText));
        } catch (Exception e) {
            LoggerUtil.warn("Text '{}' not present in element within timeout: {} seconds", expectedText, timeoutSeconds);
            return false;
        }
    }

    /**
     * Check if element is displayed (without waiting)
     *
     * @param element WebElement to check
     * @return true if element is displayed, false otherwise
     */
    public boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            LoggerUtil.debug("Element is not displayed");
            return false;
        }
    }

    /**
     * Check if element is enabled (without waiting)
     *
     * @param element WebElement to check
     * @return true if element is enabled, false otherwise
     */
    public boolean isElementEnabled(WebElement element) {
        try {
            return element.isEnabled();
        } catch (Exception e) {
            LoggerUtil.debug("Element is not enabled");
            return false;
        }
    }
}
