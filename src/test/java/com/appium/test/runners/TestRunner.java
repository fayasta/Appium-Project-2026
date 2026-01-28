package com.appium.test.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Base Cucumber Test Runner using TestNG
 * This runner can be used for both Android and iOS tests
 * Platform type should be set via system property or in concrete runners
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.appium.test.stepdefinitions"},
        plugin = {
                "pretty",
                "html:test-output/reports/cucumber-reports/cucumber.html",
                "json:test-output/reports/cucumber-reports/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        dryRun = false,
        tags = "@smoke or @login"
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // This class extends AbstractTestNGCucumberTests which provides
    // TestNG integration with Cucumber
    // The scenarios() method is inherited and will run all scenarios
}
