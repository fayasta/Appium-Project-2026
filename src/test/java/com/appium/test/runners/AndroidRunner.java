package com.appium.test.runners;

import com.appium.framework.config.PlatformType;
import com.appium.test.stepdefinitions.Hooks;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;

/**
 * Cucumber Test Runner for Android Platform
 * Executes tests on Android devices/emulators
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.appium.test.stepdefinitions"},
        plugin = {
                "pretty",
                "html:test-output/reports/android/cucumber.html",
                "json:test-output/reports/android/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        dryRun = false,
        tags = "@smoke or @login or @home"
)
public class AndroidRunner extends AbstractTestNGCucumberTests {

    /**
     * Set up Android platform before running tests
     */
    @BeforeClass(alwaysRun = true)
    public void setUp() {
        // Set platform type to LOCAL_ANDROID
        // Can be changed to SAUCELABS_ANDROID via system property
        String platform = System.getProperty("platform", "LOCAL_ANDROID");
        PlatformType platformType = PlatformType.valueOf(platform);
        Hooks.setPlatformType(platformType);

        System.out.println("=".repeat(80));
        System.out.println("Starting Android Test Execution");
        System.out.println("Platform: " + platformType);
        System.out.println("=".repeat(80));
    }
}
