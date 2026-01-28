package com.appium.framework.pages;

import com.appium.framework.config.DriverFactory;
import com.appium.framework.utils.LoggerUtil;
import com.appium.framework.utils.WaitHelper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HidesKeyboard;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import java.util.Collections;
import java.util.Set;

/**
 * Base page class containing common methods for all page objects
 * All page objects should extend this class
 */
public abstract class BasePage {

    protected AppiumDriver driver;
    protected WaitHelper waitHelper;

    /**
     * Constructor to initialize BasePage
     *
     * @param driver AppiumDriver instance
     */
    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver, DriverFactory.getConfig().getExplicitWait());
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    /**
     * Click on an element
     *
     * @param element     WebElement to click
     * @param elementName Name of the element (for logging)
     */
    protected void click(WebElement element, String elementName) {
        try {
            waitHelper.waitForElementToBeClickable(element);
            element.click();
            LoggerUtil.info("Clicked on element: " + elementName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to click on element: " + elementName, e);
            throw e;
        }
    }

    /**
     * Send keys to an element
     *
     * @param element     WebElement to send keys to
     * @param text        Text to enter
     * @param elementName Name of the element (for logging)
     */
    protected void sendKeys(WebElement element, String text, String elementName) {
        try {
            waitHelper.waitForElementToBeVisible(element);
            element.clear();
            element.sendKeys(text);
            LoggerUtil.info("Entered text '{}' in element: {}", text, elementName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to enter text in element: " + elementName, e);
            throw e;
        }
    }

    /**
     * Get text from an element
     *
     * @param element     WebElement to get text from
     * @param elementName Name of the element (for logging)
     * @return Text content of the element
     */
    protected String getText(WebElement element, String elementName) {
        try {
            waitHelper.waitForElementToBeVisible(element);
            String text = element.getText();
            LoggerUtil.info("Retrieved text '{}' from element: {}", text, elementName);
            return text;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get text from element: " + elementName, e);
            throw e;
        }
    }

    /**
     * Check if element is displayed
     *
     * @param element     WebElement to check
     * @param elementName Name of the element (for logging)
     * @return true if element is displayed, false otherwise
     */
    protected boolean isElementDisplayed(WebElement element, String elementName) {
        try {
            boolean isDisplayed = waitHelper.isElementDisplayed(element);
            LoggerUtil.info("Element '{}' displayed status: {}", elementName, isDisplayed);
            return isDisplayed;
        } catch (Exception e) {
            LoggerUtil.debug("Element '{}' is not displayed", elementName);
            return false;
        }
    }

    /**
     * Check if element is enabled
     *
     * @param element     WebElement to check
     * @param elementName Name of the element (for logging)
     * @return true if element is enabled, false otherwise
     */
    protected boolean isElementEnabled(WebElement element, String elementName) {
        try {
            boolean isEnabled = waitHelper.isElementEnabled(element);
            LoggerUtil.info("Element '{}' enabled status: {}", elementName, isEnabled);
            return isEnabled;
        } catch (Exception e) {
            LoggerUtil.debug("Element '{}' is not enabled", elementName);
            return false;
        }
    }

    /**
     * Wait for element to be visible
     *
     * @param element WebElement to wait for
     */
    protected void waitForElementToBeVisible(WebElement element) {
        waitHelper.waitForElementToBeVisible(element);
    }

    /**
     * Wait for element to be clickable
     *
     * @param element WebElement to wait for
     */
    protected void waitForElementToBeClickable(WebElement element) {
        waitHelper.waitForElementToBeClickable(element);
    }

    /**
     * Get attribute value from element
     *
     * @param element       WebElement
     * @param attributeName Attribute name
     * @param elementName   Name of the element (for logging)
     * @return Attribute value
     */
    protected String getAttribute(WebElement element, String attributeName, String elementName) {
        try {
            waitHelper.waitForElementToBeVisible(element);
            String value = element.getAttribute(attributeName);
            LoggerUtil.info("Retrieved attribute '{}' value '{}' from element: {}", attributeName, value, elementName);
            return value;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get attribute '{}' from element: {}", attributeName, elementName, e);
            throw e;
        }
    }

    /**
     * Scroll to element using JavaScript (works in WEBVIEW context)
     *
     * @param element     WebElement to scroll to
     * @param elementName Name of the element (for logging)
     */
    protected void scrollToElement(WebElement element, String elementName) {
        try {
            LoggerUtil.info("Scrolling to element: " + elementName);

            // Use JavaScript to scroll the element into view
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                element
            );

            // Wait a moment for scroll to complete
            Thread.sleep(500);

            LoggerUtil.info("Successfully scrolled to element: " + elementName);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LoggerUtil.warn("Scroll interrupted for element: " + elementName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to element: " + elementName, e);
            throw e;
        }
    }

    /**
     * Tap on element using touch action
     *
     * @param element     WebElement to tap
     * @param elementName Name of the element (for logging)
     */
    protected void tap(WebElement element, String elementName) {
        try {
            waitHelper.waitForElementToBeVisible(element);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);

            tap.addAction(finger.createPointerMove(Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    element.getLocation().getX() + element.getSize().getWidth() / 2,
                    element.getLocation().getY() + element.getSize().getHeight() / 2));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(tap));
            LoggerUtil.info("Tapped on element: " + elementName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to tap on element: " + elementName, e);
            throw e;
        }
    }

    /**
     * Hide keyboard (mobile-specific)
     */
    protected void hideKeyboard() {
        try {
            // Check if driver supports hiding keyboard
            if (driver instanceof HidesKeyboard) {
                ((HidesKeyboard) driver).hideKeyboard();
                LoggerUtil.info("Keyboard hidden");
            }
        } catch (Exception e) {
            LoggerUtil.debug("Keyboard not present or already hidden");
        }
    }

    /**
     * Get current context (NATIVE_APP or WEBVIEW)
     *
     * @return Current context handle
     */
    protected String getCurrentContext() {
        try {
            if (driver instanceof SupportsContextSwitching) {
                String context = ((SupportsContextSwitching) driver).getContext();
                LoggerUtil.info("Current context: " + context);
                return context;
            } else {
                LoggerUtil.warn("Driver does not support context switching");
                return "NATIVE_APP";
            }
        } catch (Exception e) {
            LoggerUtil.error("Failed to get current context", e);
            return null;
        }
    }

    /**
     * Switch to WEBVIEW context for browser testing
     * Call this method when testing web pages in mobile browsers (Chrome/Safari)
     * Waits up to 30 seconds for WEBVIEW context to appear
     *
     * @return true if successfully switched to webview, false otherwise
     */
    protected boolean switchToWebContext() {
        return switchToWebContext(30);
    }

    /**
     * Switch to WEBVIEW context with custom timeout
     *
     * @param timeoutSeconds Maximum time to wait for WEBVIEW context (in seconds)
     * @return true if successfully switched to webview, false otherwise
     */
    protected boolean switchToWebContext(int timeoutSeconds) {
        try {
            if (!(driver instanceof SupportsContextSwitching)) {
                LoggerUtil.warn("Driver does not support context switching");
                return false;
            }

            SupportsContextSwitching contextDriver = (SupportsContextSwitching) driver;
            long startTime = System.currentTimeMillis();
            long endTime = startTime + (timeoutSeconds * 1000L);

            LoggerUtil.info("Waiting for WEBVIEW context (timeout: " + timeoutSeconds + " seconds)...");

            // Retry loop - wait for WEBVIEW context to appear
            while (System.currentTimeMillis() < endTime) {
                Set<String> contextHandles = contextDriver.getContextHandles();
                LoggerUtil.debug("Available contexts: " + contextHandles);

                for (String context : contextHandles) {
                    if (context.contains("WEBVIEW") || context.contains("CHROMIUM")) {
                        contextDriver.context(context);
                        LoggerUtil.info("Successfully switched to web context: " + context);
                        return true;
                    }
                }

                // WEBVIEW not found yet, wait and retry
                LoggerUtil.debug("WEBVIEW context not found yet, waiting...");
                try {
                    Thread.sleep(500); // Wait 500ms before retrying
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    LoggerUtil.warn("Wait interrupted");
                    return false;
                }
            }

            // Timeout reached
            Set<String> finalContexts = contextDriver.getContextHandles();
            LoggerUtil.warn("Timeout waiting for WEBVIEW context. Available contexts: " + finalContexts);
            return false;

        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to web context", e);
            return false;
        }
    }

    /**
     * Switch to NATIVE_APP context
     */
    protected void switchToNativeContext() {
        try {
            if (driver instanceof SupportsContextSwitching) {
                ((SupportsContextSwitching) driver).context("NATIVE_APP");
                LoggerUtil.info("Switched to native context");
            } else {
                LoggerUtil.warn("Driver does not support context switching");
            }
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to native context", e);
        }
    }

    /**
     * Dismiss Safari "Save Password" prompt by clicking "Not Now"
     * This is a native iOS dialog that appears after login in Safari
     *
     * @return true if prompt was dismissed, false if prompt not found
     */
    public boolean dismissSafariSavePasswordPrompt() {
        try {
            LoggerUtil.info("Checking for Safari Save Password prompt...");

            // Save current context
            String originalContext = null;
            if (driver instanceof SupportsContextSwitching) {
                originalContext = ((SupportsContextSwitching) driver).getContext();
            }

            // Switch to native context to interact with iOS dialog
            switchToNativeContext();

            // Wait a bit for prompt to appear
            Thread.sleep(1000);

            // Try to find and click "Not Now" button
            try {
                // iOS 13+ uses accessibility id
                org.openqa.selenium.WebElement notNowButton = driver.findElement(
                    org.openqa.selenium.By.name("Not Now")
                );

                if (notNowButton.isDisplayed()) {
                    notNowButton.click();
                    LoggerUtil.info("Clicked 'Not Now' on Safari Save Password prompt");
                    Thread.sleep(500); // Wait for dialog to dismiss

                    // Switch back to original context
                    if (originalContext != null && originalContext.contains("WEBVIEW")) {
                        switchToWebContext();
                    }

                    return true;
                }
            } catch (org.openqa.selenium.NoSuchElementException e) {
                LoggerUtil.debug("Save Password prompt not found - continuing");

                // Switch back to original context
                if (originalContext != null && originalContext.contains("WEBVIEW")) {
                    switchToWebContext();
                }

                return false;
            }

            // Switch back to original context
            if (originalContext != null && originalContext.contains("WEBVIEW")) {
                switchToWebContext();
            }

            return false;
        } catch (Exception e) {
            LoggerUtil.error("Error dismissing Safari Save Password prompt", e);
            return false;
        }
    }

    /**
     * Verify element text contains expected text
     *
     * @param element      WebElement to verify
     * @param expectedText Expected text
     * @param elementName  Name of the element (for logging)
     * @return true if text matches, false otherwise
     */
    protected boolean verifyElementTextContains(WebElement element, String expectedText, String elementName) {
        try {
            String actualText = getText(element, elementName);
            boolean contains = actualText.contains(expectedText);
            if (contains) {
                LoggerUtil.info("Element '{}' text contains expected text: '{}'", elementName, expectedText);
            } else {
                LoggerUtil.warn("Element '{}' text '{}' does not contain expected text: '{}'",
                        elementName, actualText, expectedText);
            }
            return contains;
        } catch (Exception e) {
            LoggerUtil.error("Failed to verify element text for: " + elementName, e);
            return false;
        }
    }
}
