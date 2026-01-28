package com.appium.test.runners;

import com.appium.framework.config.PlatformType;
import com.appium.test.stepdefinitions.Hooks;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;

/**
 * Cucumber Test Runner for iOS Safari Browser
 * Executes tests on Safari browser in iOS devices/simulators
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.appium.test.stepdefinitions"},
        plugin = {
                "pretty",
                "html:test-output/reports/ios-safari/cucumber.html",
                "json:test-output/reports/ios-safari/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        dryRun = false,
        tags = "@saucedemo or @browser"
)
public class iOSSafariRunner extends AbstractTestNGCucumberTests {

    /**
     * Set up iOS Safari browser platform before running tests
     */
    @BeforeClass(alwaysRun = true)
    public void setUp() {
        // Set platform type to LOCAL_IOS_SAFARI
        PlatformType platformType = PlatformType.LOCAL_IOS_SAFARI;
        Hooks.setPlatformType(platformType);

        System.out.println("=".repeat(80));
        System.out.println("Starting iOS Safari Browser Test Execution");
        System.out.println("Platform: " + platformType);
        System.out.println("Target URL: https://saucedemo.com");
        System.out.println("=".repeat(80));
    }
}
