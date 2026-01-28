package com.appium.framework.config;

/**
 * Enum to define different platform types for test execution
 */
public enum PlatformType {
    /**
     * Local Android device or emulator
     */
    LOCAL_ANDROID("local-android"),

    /**
     * Local iOS device or simulator
     */
    LOCAL_IOS("local-ios"),

    /**
     * Android execution on SauceLabs cloud
     */
    SAUCELABS_ANDROID("saucelabs-android"),

    /**
     * iOS execution on SauceLabs cloud
     */
    SAUCELABS_IOS("saucelabs-ios"),

    /**
     * Local Android Chrome browser testing
     */
    LOCAL_ANDROID_CHROME("local-android-chrome"),

    /**
     * Local iOS Safari browser testing
     */
    LOCAL_IOS_SAFARI("local-ios-safari");

    private final String configFileName;

    PlatformType(String configFileName) {
        this.configFileName = configFileName;
    }

    /**
     * Get the configuration file name for this platform type
     *
     * @return Configuration file name (without .properties extension)
     */
    public String getConfigFileName() {
        return configFileName;
    }

    /**
     * Check if this platform is for SauceLabs execution
     *
     * @return true if SauceLabs platform, false otherwise
     */
    public boolean isSauceLabs() {
        return this == SAUCELABS_ANDROID || this == SAUCELABS_IOS;
    }

    /**
     * Check if this platform is for Android
     *
     * @return true if Android platform, false otherwise
     */
    public boolean isAndroid() {
        return this == LOCAL_ANDROID || this == SAUCELABS_ANDROID || this == LOCAL_ANDROID_CHROME;
    }

    /**
     * Check if this platform is for iOS
     *
     * @return true if iOS platform, false otherwise
     */
    public boolean isIOS() {
        return this == LOCAL_IOS || this == SAUCELABS_IOS || this == LOCAL_IOS_SAFARI;
    }

    /**
     * Check if this platform is for browser testing
     *
     * @return true if browser platform, false otherwise
     */
    public boolean isBrowser() {
        return this == LOCAL_ANDROID_CHROME || this == LOCAL_IOS_SAFARI;
    }
}
