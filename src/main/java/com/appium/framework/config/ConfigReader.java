package com.appium.framework.config;

import com.appium.framework.utils.LoggerUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration reader to load properties from configuration files
 */
public class ConfigReader {

    private Properties properties;
    private final PlatformType platformType;

    /**
     * Constructor to initialize ConfigReader with platform type
     *
     * @param platformType The platform type to load configuration for
     */
    public ConfigReader(PlatformType platformType) {
        this.platformType = platformType;
        loadProperties();
    }

    /**
     * Load properties from the configuration file based on platform type
     */
    private void loadProperties() {
        properties = new Properties();
        String configFileName = platformType.getConfigFileName() + ".properties";
        String configPath = "src/test/resources/config/" + configFileName;

        try (InputStream input = new FileInputStream(configPath)) {
            properties.load(input);
            LoggerUtil.info("Configuration loaded successfully from: " + configFileName);
        } catch (IOException e) {
            LoggerUtil.error("Failed to load configuration file: " + configFileName);
            throw new RuntimeException("Configuration file not found: " + configPath, e);
        }
    }

    /**
     * Get property value by key, with environment variable override support
     *
     * @param key The property key
     * @return The property value or null if not found
     */
    public String getProperty(String key) {
        // First check environment variables (allows runtime override)
        String envValue = System.getenv(key.toUpperCase().replace(".", "_"));
        if (envValue != null && !envValue.isEmpty()) {
            return envValue;
        }

        // Fall back to properties file
        return properties.getProperty(key);
    }

    /**
     * Get property value with default fallback
     *
     * @param key          The property key
     * @param defaultValue Default value if property not found
     * @return The property value or default value
     */
    public String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value != null ? value : defaultValue;
    }

    /**
     * Get platform name (Android or iOS)
     *
     * @return Platform name
     */
    public String getPlatformName() {
        return getProperty("platformName");
    }

    /**
     * Get device name
     *
     * @return Device name
     */
    public String getDeviceName() {
        return getProperty("deviceName");
    }

    /**
     * Get platform version
     *
     * @return Platform version
     */
    public String getPlatformVersion() {
        return getProperty("platformVersion");
    }

    /**
     * Get app path
     *
     * @return Application file path
     */
    public String getAppPath() {
        return getProperty("app");
    }

    /**
     * Get app package (Android only)
     *
     * @return App package name
     */
    public String getAppPackage() {
        return getProperty("appPackage");
    }

    /**
     * Get app activity (Android only)
     *
     * @return App activity name
     */
    public String getAppActivity() {
        return getProperty("appActivity");
    }

    /**
     * Get bundle ID (iOS only)
     *
     * @return Bundle ID
     */
    public String getBundleId() {
        return getProperty("bundleId");
    }

    /**
     * Get automation name
     *
     * @return Automation name (UiAutomator2 for Android, XCUITest for iOS)
     */
    public String getAutomationName() {
        return getProperty("automationName");
    }

    /**
     * Get Appium server URL
     *
     * @return Appium server URL
     */
    public String getAppiumUrl() {
        return getProperty("appium.url", "http://127.0.0.1:4723");
    }

    /**
     * Get SauceLabs username
     *
     * @return SauceLabs username
     */
    public String getSauceLabsUsername() {
        return getProperty("saucelabs.username");
    }

    /**
     * Get SauceLabs access key
     *
     * @return SauceLabs access key
     */
    public String getSauceLabsAccessKey() {
        return getProperty("saucelabs.accessKey");
    }

    /**
     * Get SauceLabs URL
     *
     * @return SauceLabs hub URL
     */
    public String getSauceLabsUrl() {
        return getProperty("saucelabs.url", "https://ondemand.saucelabs.com/wd/hub");
    }

    /**
     * Get implicit wait timeout
     *
     * @return Implicit wait timeout in seconds
     */
    public int getImplicitWait() {
        return Integer.parseInt(getProperty("implicitWait", "10"));
    }

    /**
     * Get explicit wait timeout
     *
     * @return Explicit wait timeout in seconds
     */
    public int getExplicitWait() {
        return Integer.parseInt(getProperty("explicitWait", "20"));
    }

    /**
     * Check if video recording is enabled (SauceLabs)
     *
     * @return true if video recording enabled, false otherwise
     */
    public boolean isVideoRecordingEnabled() {
        return Boolean.parseBoolean(getProperty("recordVideo", "true"));
    }

    /**
     * Get browser name for web testing
     *
     * @return Browser name (Chrome, Safari, etc.)
     */
    public String getBrowserName() {
        return getProperty("browserName");
    }

    /**
     * Get browser URL for web testing
     *
     * @return Browser URL to navigate to
     */
    public String getBrowserUrl() {
        return getProperty("browserUrl");
    }

    /**
     * Get UDID for real device testing
     *
     * @return Device UDID
     */
    public String getUdid() {
        return getProperty("udid");
    }
}
