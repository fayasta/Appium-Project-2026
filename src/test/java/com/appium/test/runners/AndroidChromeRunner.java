package com.appium.test.runners;

import com.appium.framework.config.PlatformType;
import com.appium.test.stepdefinitions.Hooks;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;

/**
 * Cucumber Test Runner for Android Chrome Browser
 * Executes tests on Chrome browser in Android devices/emulators
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.appium.test.stepdefinitions"},
        plugin = {
                "pretty",
                "html:test-output/reports/android-chrome/cucumber.html",
                "json:test-output/reports/android-chrome/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        dryRun = false,
        tags = "@saucedemo or @browser"
)
public class AndroidChromeRunner extends AbstractTestNGCucumberTests {

    /**
     * Set up Android Chrome browser platform before running tests
     */
    @BeforeClass(alwaysRun = true)
    public void setUp() {
        // Set platform type to LOCAL_ANDROID_CHROME
        PlatformType platformType = PlatformType.LOCAL_ANDROID_CHROME;
        Hooks.setPlatformType(platformType);

        System.out.println("=".repeat(80));
        System.out.println("Starting Android Chrome Browser Test Execution");
        System.out.println("Platform: " + platformType);
        System.out.println("Target URL: https://saucedemo.com");
        System.out.println("=".repeat(80));
    }
}
