package com.appium.framework.config;

import com.appium.framework.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Factory class to initialize and manage Appium driver instances
 * Supports ThreadLocal for parallel execution
 */
public class DriverFactory {

    private static final ThreadLocal<AppiumDriver> driverThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<ConfigReader> configThreadLocal = new ThreadLocal<>();

    /**
     * Initialize Appium driver based on platform type
     *
     * @param platformType The platform type to initialize driver for
     * @return Initialized AppiumDriver instance
     */
    public static AppiumDriver initializeDriver(PlatformType platformType) {
        ConfigReader config = new ConfigReader(platformType);
        configThreadLocal.set(config);

        LoggerUtil.info("Initializing driver for platform: " + platformType);

        AppiumDriver driver;
        DesiredCapabilities capabilities = buildCapabilities(config, platformType);

        try {
            String appiumUrl = platformType.isSauceLabs()
                    ? buildSauceLabsUrl(config)
                    : config.getAppiumUrl();

            if (platformType.isAndroid()) {
                driver = new AndroidDriver(new URL(appiumUrl), capabilities);
                LoggerUtil.info("Android driver initialized successfully");
            } else {
                driver = new IOSDriver(new URL(appiumUrl), capabilities);
                LoggerUtil.info("iOS driver initialized successfully");
            }

            // Set implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));

            driverThreadLocal.set(driver);
            return driver;

        } catch (MalformedURLException e) {
            LoggerUtil.error("Invalid Appium URL: " + e.getMessage());
            throw new RuntimeException("Failed to initialize driver due to invalid URL", e);
        } catch (Exception e) {
            LoggerUtil.error("Failed to initialize driver: " + e.getMessage());
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    /**
     * Build desired capabilities based on configuration
     *
     * @param config       Configuration reader
     * @param platformType Platform type
     * @return DesiredCapabilities object
     */
    private static DesiredCapabilities buildCapabilities(ConfigReader config, PlatformType platformType) {
        DesiredCapabilities capabilities = new DesiredCapabilities();

        // Common capabilities
        // W3C standard capability (no prefix)
        capabilities.setCapability("platformName", config.getPlatformName());
        // Appium-specific capabilities (require appium: prefix in Appium 10.0+)
        capabilities.setCapability("appium:deviceName", config.getDeviceName());
        capabilities.setCapability("appium:platformVersion", config.getPlatformVersion());
        capabilities.setCapability("appium:automationName", config.getAutomationName());
        capabilities.setCapability("appium:newCommandTimeout", 300);

        // App capability - handle local vs SauceLabs
        String appPath = config.getAppPath();
        if (appPath != null && !appPath.isEmpty()) {
            if (platformType.isSauceLabs()) {
                // SauceLabs uses storage: prefix
                capabilities.setCapability("appium:app", appPath);
            } else {
                // Local execution needs absolute path
                File app = new File(appPath);
                if (app.exists()) {
                    capabilities.setCapability("appium:app", app.getAbsolutePath());
                } else {
                    LoggerUtil.warn("App file not found: " + appPath + ". Attempting to use package/bundleId.");
                }
            }
        }

        // Platform-specific capabilities
        if (platformType.isAndroid()) {
            buildAndroidCapabilities(capabilities, config);
        } else {
            buildIOSCapabilities(capabilities, config);
        }

        // SauceLabs-specific capabilities
        if (platformType.isSauceLabs()) {
            buildSauceLabsCapabilities(capabilities, config);
        }

        // Additional capabilities from config
        String noReset = config.getProperty("noReset");
        if (noReset != null) {
            capabilities.setCapability("appium:noReset", Boolean.parseBoolean(noReset));
        }

        String fullReset = config.getProperty("fullReset");
        if (fullReset != null) {
            capabilities.setCapability("appium:fullReset", Boolean.parseBoolean(fullReset));
        }

        LoggerUtil.info("Capabilities built successfully");
        return capabilities;
    }

    /**
     * Build Android-specific capabilities
     *
     * @param capabilities DesiredCapabilities object
     * @param config       Configuration reader
     */
    private static void buildAndroidCapabilities(DesiredCapabilities capabilities, ConfigReader config) {
        String appPackage = config.getAppPackage();
        String appActivity = config.getAppActivity();

        if (appPackage != null && !appPackage.isEmpty()) {
            capabilities.setCapability("appium:appPackage", appPackage);
        }

        if (appActivity != null && !appActivity.isEmpty()) {
            capabilities.setCapability("appium:appActivity", appActivity);
        }

        // Auto grant permissions
        String autoGrant = config.getProperty("autoGrantPermissions");
        if (autoGrant != null) {
            capabilities.setCapability("appium:autoGrantPermissions", Boolean.parseBoolean(autoGrant));
        }

        // UDID for real device
        String udid = config.getProperty("udid");
        if (udid != null && !udid.isEmpty()) {
            capabilities.setCapability("appium:udid", udid);
        }
    }

    /**
     * Build iOS-specific capabilities
     *
     * @param capabilities DesiredCapabilities object
     * @param config       Configuration reader
     */
    private static void buildIOSCapabilities(DesiredCapabilities capabilities, ConfigReader config) {
        String bundleId = config.getBundleId();
        if (bundleId != null && !bundleId.isEmpty()) {
            capabilities.setCapability("appium:bundleId", bundleId);
        }

        // Auto accept/dismiss alerts
        String autoAccept = config.getProperty("autoAcceptAlerts");
        if (autoAccept != null) {
            capabilities.setCapability("appium:autoAcceptAlerts", Boolean.parseBoolean(autoAccept));
        }

        String autoDismiss = config.getProperty("autoDismissAlerts");
        if (autoDismiss != null) {
            capabilities.setCapability("appium:autoDismissAlerts", Boolean.parseBoolean(autoDismiss));
        }

        // UDID for real device
        String udid = config.getProperty("udid");
        if (udid != null && !udid.isEmpty()) {
            capabilities.setCapability("appium:udid", udid);
        }

        // Real device signing capabilities (optional)
        String xcodeOrgId = config.getProperty("xcodeOrgId");
        if (xcodeOrgId != null && !xcodeOrgId.isEmpty()) {
            capabilities.setCapability("appium:xcodeOrgId", xcodeOrgId);
        }

        String xcodeSigningId = config.getProperty("xcodeSigningId");
        if (xcodeSigningId != null && !xcodeSigningId.isEmpty()) {
            capabilities.setCapability("appium:xcodeSigningId", xcodeSigningId);
        }

        String updatedWDABundleId = config.getProperty("updatedWDABundleId");
        if (updatedWDABundleId != null && !updatedWDABundleId.isEmpty()) {
            capabilities.setCapability("appium:updatedWDABundleId", updatedWDABundleId);
        }
    }

    /**
     * Build SauceLabs-specific capabilities
     *
     * @param capabilities DesiredCapabilities object
     * @param config       Configuration reader
     */
    private static void buildSauceLabsCapabilities(DesiredCapabilities capabilities, ConfigReader config) {
        // Test name and build info
        String testName = config.getProperty("name", "Mobile Automated Test");
        String buildName = config.getProperty("build", "Build-" + System.currentTimeMillis());

        capabilities.setCapability("appium:name", testName);
        capabilities.setCapability("appium:build", buildName);

        // Recording capabilities
        if (config.isVideoRecordingEnabled()) {
            capabilities.setCapability("appium:recordVideo", true);
        }

        String recordScreenshots = config.getProperty("recordScreenshots");
        if (recordScreenshots != null) {
            capabilities.setCapability("appium:recordScreenshots", Boolean.parseBoolean(recordScreenshots));
        }

        String capturePerformance = config.getProperty("capturePerformance");
        if (capturePerformance != null) {
            capabilities.setCapability("appium:capturePerformance", Boolean.parseBoolean(capturePerformance));
        }
    }

    /**
     * Build SauceLabs URL with credentials
     *
     * @param config Configuration reader
     * @return SauceLabs hub URL with credentials
     */
    private static String buildSauceLabsUrl(ConfigReader config) {
        String username = config.getSauceLabsUsername();
        String accessKey = config.getSauceLabsAccessKey();

        if (username == null || username.isEmpty() || accessKey == null || accessKey.isEmpty()) {
            throw new RuntimeException("SauceLabs credentials not configured. " +
                    "Set SAUCELABS_USERNAME and SAUCELABS_ACCESSKEY environment variables.");
        }

        // Format: https://username:accessKey@ondemand.saucelabs.com/wd/hub
        return String.format("https://%s:%s@ondemand.saucelabs.com/wd/hub", username, accessKey);
    }

    /**
     * Get the current thread's driver instance
     *
     * @return AppiumDriver instance
     */
    public static AppiumDriver getDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new RuntimeException("Driver not initialized for current thread. Call initializeDriver() first.");
        }
        return driver;
    }

    /**
     * Get the current thread's configuration reader
     *
     * @return ConfigReader instance
     */
    public static ConfigReader getConfig() {
        ConfigReader config = configThreadLocal.get();
        if (config == null) {
            throw new RuntimeException("Config not initialized for current thread.");
        }
        return config;
    }

    /**
     * Quit the driver and clean up thread local
     */
    public static void quitDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                LoggerUtil.info("Driver quit successfully");
            } catch (Exception e) {
                LoggerUtil.error("Error while quitting driver: " + e.getMessage());
            } finally {
                driverThreadLocal.remove();
                configThreadLocal.remove();
            }
        }
    }
}
