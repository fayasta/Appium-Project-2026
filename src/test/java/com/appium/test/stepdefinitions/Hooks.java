package com.appium.test.stepdefinitions;

import com.appium.framework.config.DriverFactory;
import com.appium.framework.config.PlatformType;
import com.appium.framework.utils.LoggerUtil;
import com.appium.framework.utils.ScreenshotUtil;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Cucumber Hooks for test setup and teardown
 */
public class Hooks {

    private static PlatformType platformType;

    /**
     * Set platform type for tests
     * This is typically called from the test runner
     *
     * @param type Platform type to use
     */
    public static void setPlatformType(PlatformType type) {
        platformType = type;
    }

    /**
     * Get current platform type
     *
     * @return Current platform type
     */
    public static PlatformType getPlatformType() {
        if (platformType == null) {
            // Default to LOCAL_ANDROID if not set
            // You can also read from system property or environment variable
            String platform = System.getProperty("platform", "LOCAL_ANDROID");
            try {
                platformType = PlatformType.valueOf(platform.toUpperCase());
            } catch (IllegalArgumentException e) {
                LoggerUtil.warn("Invalid platform: " + platform + ". Defaulting to LOCAL_ANDROID");
                platformType = PlatformType.LOCAL_ANDROID;
            }
        }
        return platformType;
    }

    /**
     * Before hook - executed before each scenario
     *
     * @param scenario Cucumber scenario
     */
    @Before
    public void setUp(Scenario scenario) {
        try {
            LoggerUtil.logScenarioStart(scenario.getName());
            LoggerUtil.info("Setting up test environment...");
            LoggerUtil.info("Platform: " + getPlatformType());

            // Initialize driver
            DriverFactory.initializeDriver(getPlatformType());

            LoggerUtil.info("Driver initialized successfully");
            LoggerUtil.info("Tags: " + scenario.getSourceTagNames());

        } catch (Exception e) {
            LoggerUtil.error("Failed to set up test environment", e);
            throw new RuntimeException("Test setup failed", e);
        }
    }

    /**
     * After hook - executed after each scenario
     *
     * @param scenario Cucumber scenario
     */
    @After
    public void tearDown(Scenario scenario) {
        try {
            AppiumDriver driver = DriverFactory.getDriver();

            // Take screenshot for both passed and failed scenarios
            if (scenario.isFailed()) {
                LoggerUtil.error("Scenario failed: " + scenario.getName());

                try {
                    // Take screenshot and attach to report
                    byte[] screenshot = ScreenshotUtil.takeScreenshotAsBytes(driver);
                    scenario.attach(screenshot, "image/png", "Failed_Screenshot");

                    // Also save screenshot to file
                    String screenshotPath = ScreenshotUtil.takeScreenshotOnFailure(driver, scenario.getName());
                    LoggerUtil.info("Screenshot saved at: " + screenshotPath);

                } catch (Exception e) {
                    LoggerUtil.error("Failed to capture screenshot", e);
                }
            } else {
                LoggerUtil.info("Scenario passed: " + scenario.getName());

                try {
                    // Take screenshot and attach to report
                    byte[] screenshot = ScreenshotUtil.takeScreenshotAsBytes(driver);
                    scenario.attach(screenshot, "image/png", "Passed_Screenshot");

                    // Also save screenshot to file
                    String screenshotPath = ScreenshotUtil.takeScreenshotOnSuccess(driver, scenario.getName());
                    LoggerUtil.info("Screenshot saved at: " + screenshotPath);

                } catch (Exception e) {
                    LoggerUtil.error("Failed to capture screenshot", e);
                }
            }

            String status = scenario.isFailed() ? "FAILED" : "PASSED";
            LoggerUtil.logScenarioEnd(scenario.getName(), status);

        } catch (Exception e) {
            LoggerUtil.error("Error during teardown", e);
        } finally {
            // Quit driver
            try {
                DriverFactory.quitDriver();
                LoggerUtil.info("Driver quit successfully");
            } catch (Exception e) {
                LoggerUtil.error("Failed to quit driver", e);
            }
        }
    }

    /**
     * Before all hook - executed once before all scenarios
     * Can be used for suite-level setup
     */
    @Before(order = 0)
    public void beforeAll() {
        LoggerUtil.info("=".repeat(80));
        LoggerUtil.info("Starting Test Execution");
        LoggerUtil.info("Platform: " + getPlatformType());
        LoggerUtil.info("=".repeat(80));
    }

    /**
     * After all hook - executed once after all scenarios
     * Can be used for suite-level teardown
     */
    @After(order = Integer.MAX_VALUE)
    public void afterAll(Scenario scenario) {
        LoggerUtil.info("=".repeat(80));
        LoggerUtil.info("Test Execution Completed");
        LoggerUtil.info("=".repeat(80));
    }
}
