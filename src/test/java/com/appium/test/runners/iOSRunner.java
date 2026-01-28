package com.appium.test.runners;

import com.appium.framework.config.PlatformType;
import com.appium.test.stepdefinitions.Hooks;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;

/**
 * Cucumber Test Runner for iOS Platform
 * Executes tests on iOS devices/simulators
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.appium.test.stepdefinitions"},
        plugin = {
                "pretty",
                "html:test-output/reports/ios/cucumber.html",
                "json:test-output/reports/ios/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        dryRun = false,
        tags = "@smoke or @login or @home"
)
public class iOSRunner extends AbstractTestNGCucumberTests {

    /**
     * Set up iOS platform before running tests
     */
    @BeforeClass(alwaysRun = true)
    public void setUp() {
        // Set platform type to LOCAL_IOS
        // Can be changed to SAUCELABS_IOS via system property
        String platform = System.getProperty("platform", "LOCAL_IOS");
        PlatformType platformType = PlatformType.valueOf(platform);
        Hooks.setPlatformType(platformType);

        System.out.println("=".repeat(80));
        System.out.println("Starting iOS Test Execution");
        System.out.println("Platform: " + platformType);
        System.out.println("=".repeat(80));
    }
}
