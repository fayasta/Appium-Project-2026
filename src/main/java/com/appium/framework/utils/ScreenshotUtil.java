package com.appium.framework.utils;

import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class for capturing screenshots
 */
public class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "test-output/screenshots/";

    /**
     * Take screenshot and save to file
     *
     * @param driver       AppiumDriver instance
     * @param scenarioName Name of the scenario/test
     * @return File path of saved screenshot
     */
    public static String takeScreenshot(AppiumDriver driver, String scenarioName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = sanitizeFileName(scenarioName) + "_" + timestamp + ".png";
        String filePath = SCREENSHOT_DIR + fileName;

        try {
            // Ensure screenshot directory exists
            File directory = new File(SCREENSHOT_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Capture screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);

            // Copy screenshot to destination
            FileUtils.copyFile(srcFile, destFile);

            LoggerUtil.info("Screenshot captured successfully: " + filePath);
            return destFile.getAbsolutePath();

        } catch (IOException e) {
            LoggerUtil.error("Failed to capture screenshot: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Take screenshot and return as byte array (useful for reporting)
     *
     * @param driver AppiumDriver instance
     * @return Screenshot as byte array
     */
    public static byte[] takeScreenshotAsBytes(AppiumDriver driver) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            LoggerUtil.debug("Screenshot captured as byte array");
            return screenshot;
        } catch (Exception e) {
            LoggerUtil.error("Failed to capture screenshot as bytes: " + e.getMessage(), e);
            return new byte[0];
        }
    }

    /**
     * Take screenshot for failed test
     *
     * @param driver       AppiumDriver instance
     * @param scenarioName Name of the failed scenario
     * @return File path of saved screenshot
     */
    public static String takeScreenshotOnFailure(AppiumDriver driver, String scenarioName) {
        String failureFileName = "FAILED_" + scenarioName;
        LoggerUtil.error("Test failed - capturing screenshot: " + failureFileName);
        return takeScreenshot(driver, failureFileName);
    }

    /**
     * Take screenshot for passed test
     *
     * @param driver       AppiumDriver instance
     * @param scenarioName Name of the passed scenario
     * @return File path of saved screenshot
     */
    public static String takeScreenshotOnSuccess(AppiumDriver driver, String scenarioName) {
        String successFileName = "PASSED_" + scenarioName;
        LoggerUtil.info("Test passed - capturing screenshot: " + successFileName);
        return takeScreenshot(driver, successFileName);
    }

    /**
     * Sanitize file name by removing special characters
     *
     * @param fileName Original file name
     * @return Sanitized file name
     */
    private static String sanitizeFileName(String fileName) {
        // Remove special characters and replace spaces with underscores
        return fileName.replaceAll("[^a-zA-Z0-9.-]", "_");
    }

    /**
     * Get screenshot directory path
     *
     * @return Screenshot directory path
     */
    public static String getScreenshotDirectory() {
        return SCREENSHOT_DIR;
    }

    /**
     * Clean up old screenshots (optional maintenance)
     *
     * @param daysOld Delete screenshots older than specified days
     */
    public static void cleanupOldScreenshots(int daysOld) {
        File directory = new File(SCREENSHOT_DIR);
        if (!directory.exists()) {
            return;
        }

        File[] files = directory.listFiles();
        if (files == null) {
            return;
        }

        long cutoffTime = System.currentTimeMillis() - (daysOld * 24L * 60 * 60 * 1000);
        int deletedCount = 0;

        for (File file : files) {
            if (file.lastModified() < cutoffTime) {
                if (file.delete()) {
                    deletedCount++;
                }
            }
        }

        LoggerUtil.info("Cleaned up {} old screenshot(s)", deletedCount);
    }
}
