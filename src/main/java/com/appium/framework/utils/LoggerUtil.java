package com.appium.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class for logging using Log4j2
 * Provides centralized logging methods for the framework
 */
public class LoggerUtil {

    private static final Logger logger = LogManager.getLogger(LoggerUtil.class);

    /**
     * Log info level message
     *
     * @param message Message to log
     */
    public static void info(String message) {
        logger.info(message);
    }

    /**
     * Log info level message with parameters
     *
     * @param message Message format
     * @param params  Parameters to format message with
     */
    public static void info(String message, Object... params) {
        logger.info(message, params);
    }

    /**
     * Log debug level message
     *
     * @param message Message to log
     */
    public static void debug(String message) {
        logger.debug(message);
    }

    /**
     * Log debug level message with parameters
     *
     * @param message Message format
     * @param params  Parameters to format message with
     */
    public static void debug(String message, Object... params) {
        logger.debug(message, params);
    }

    /**
     * Log warn level message
     *
     * @param message Message to log
     */
    public static void warn(String message) {
        logger.warn(message);
    }

    /**
     * Log warn level message with parameters
     *
     * @param message Message format
     * @param params  Parameters to format message with
     */
    public static void warn(String message, Object... params) {
        logger.warn(message, params);
    }

    /**
     * Log error level message
     *
     * @param message Message to log
     */
    public static void error(String message) {
        logger.error(message);
    }

    /**
     * Log error level message with exception
     *
     * @param message Message to log
     * @param throwable Exception to log
     */
    public static void error(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    /**
     * Log error level message with parameters
     *
     * @param message Message format
     * @param params  Parameters to format message with
     */
    public static void error(String message, Object... params) {
        logger.error(message, params);
    }

    /**
     * Log fatal level message
     *
     * @param message Message to log
     */
    public static void fatal(String message) {
        logger.fatal(message);
    }

    /**
     * Log fatal level message with exception
     *
     * @param message Message to log
     * @param throwable Exception to log
     */
    public static void fatal(String message, Throwable throwable) {
        logger.fatal(message, throwable);
    }

    /**
     * Log a test step for better readability in logs
     *
     * @param stepDescription Description of the test step
     */
    public static void logTestStep(String stepDescription) {
        logger.info("========== TEST STEP: {} ==========", stepDescription);
    }

    /**
     * Log test scenario start
     *
     * @param scenarioName Name of the scenario
     */
    public static void logScenarioStart(String scenarioName) {
        logger.info("#################### SCENARIO START: {} ####################", scenarioName);
    }

    /**
     * Log test scenario end
     *
     * @param scenarioName Name of the scenario
     * @param status       Status of the scenario (PASSED/FAILED)
     */
    public static void logScenarioEnd(String scenarioName, String status) {
        logger.info("#################### SCENARIO END: {} - STATUS: {} ####################", scenarioName, status);
    }
}
