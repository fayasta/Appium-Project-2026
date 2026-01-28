# Appium Mobile Automation Framework

A comprehensive BDD-based mobile automation framework for testing Android and iOS applications using Appium, Cucumber, TestNG, and ExtentReports.

## 🚀 Getting Started

**New to this framework?** Start here:

1. **🍎 [MACOS_SETUP_GUIDE.md](MACOS_SETUP_GUIDE.md)** - **macOS users start here!** Complete setup for Mac
2. **📋 [QUICKSTART_GUIDE.md](QUICKSTART_GUIDE.md)** - Step-by-step guide to run your first test with an APK/IPA
3. **📱 [TESTING_PREINSTALLED_APPS.md](TESTING_PREINSTALLED_APPS.md)** - Test without APK/IPA! Use Chrome, Safari, Calculator, etc.
4. **🗺️ [ROADMAP.md](ROADMAP.md)** - Your journey from setup to production-ready framework
5. **🏗️ [APPIUM_ARCHITECTURE.md](APPIUM_ARCHITECTURE.md)** - How Appium works & why it needs UIAutomator2/XCUITest
6. **📊 [FRAMEWORK_COMPARISON.md](FRAMEWORK_COMPARISON.md)** - Why Appium vs Espresso/XCUITest/UIAutomator2

**Quick Commands:**
```bash
# Install Appium
npm install -g appium && appium driver install uiautomator2

# Start Appium
appium

# Run your first test (after setup)
mvn clean test -Dtest=AndroidRunner
```

## Table of Contents
- [Why Appium?](#why-appium)
- [Framework Architecture](#framework-architecture)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Creating New Tests](#creating-new-tests)
- [Locator Strategies](#locator-strategies)
- [Reporting](#reporting)
- [SauceLabs Integration](#saucelabs-integration)
- [Troubleshooting](#troubleshooting)

## Why Appium?

This framework uses **Appium** for mobile test automation. Wondering if Appium is the right choice for your project?

**📖 See [FRAMEWORK_COMPARISON.md](FRAMEWORK_COMPARISON.md)** for a detailed comparison of:
- **Appium** vs **Espresso** vs **XCUITest** vs **UIAutomator2**
- When to use each framework
- Pros and cons of each approach
- Decision trees to help you choose
- How to combine frameworks for optimal results

**Quick Answer:** Use Appium when you need:
- ✅ Cross-platform support (iOS + Android)
- ✅ Multiple programming language options
- ✅ Black-box testing without source code
- ✅ Hybrid or mobile web app testing
- ✅ Flexibility and large ecosystem

## Framework Architecture

This framework follows industry-standard design patterns:
- **Page Object Model (POM)**: Separates page/screen logic from test logic
- **BDD with Cucumber**: Write tests in business-readable Gherkin language
- **TestNG**: Test execution and parallel testing support
- **ExtentReports**: Rich HTML reporting with screenshots
- **Log4j2**: Comprehensive logging framework

## Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 11+ | Programming language |
| Maven | 3.x | Build and dependency management |
| Appium Java Client | 9.3.0 | Mobile automation library |
| Selenium | 4.18.1 | WebDriver foundation |
| Cucumber | 7.18.1 | BDD framework |
| TestNG | 7.10.2 | Test execution framework |
| ExtentReports | 1.14.0 | Test reporting |
| Log4j2 | 2.23.1 | Logging |

## Project Structure

```
testing-appium/
├── src/
│   ├── main/java/com/appium/framework/
│   │   ├── config/              # Configuration and driver management
│   │   │   ├── ConfigReader.java
│   │   │   ├── DriverFactory.java
│   │   │   └── PlatformType.java
│   │   ├── pages/               # Page Object classes
│   │   │   ├── BasePage.java
│   │   │   ├── android/         # Android-specific page objects
│   │   │   └── ios/             # iOS-specific page objects
│   │   └── utils/               # Utility classes
│   │       ├── LoggerUtil.java
│   │       ├── WaitHelper.java
│   │       └── ScreenshotUtil.java
│   └── test/
│       ├── java/com/appium/test/
│       │   ├── runners/         # Cucumber test runners
│       │   │   ├── TestRunner.java
│       │   │   ├── AndroidRunner.java
│       │   │   └── iOSRunner.java
│       │   └── stepdefinitions/ # Cucumber step definitions
│       │       ├── Hooks.java
│       │       ├── LoginSteps.java
│       │       └── HomeSteps.java
│       └── resources/
│           ├── features/        # Gherkin feature files
│           ├── config/          # Environment configurations
│           ├── testng.xml       # TestNG suite configuration
│           ├── log4j2.xml       # Logging configuration
│           └── extent.properties # Report configuration
├── apps/
│   ├── android/                 # Android APK files
│   └── ios/                     # iOS app files
└── test-output/
    ├── reports/                 # Test reports
    ├── screenshots/             # Test screenshots
    └── logs/                    # Application logs
```

## Prerequisites

### Common Requirements
- Java JDK 11 or higher
- Maven 3.6 or higher
- Appium Server 2.x
- Node.js 14+ (18 or 20 LTS recommended)
- npm 6+ (comes bundled with Node.js)

### Android Requirements
- Android SDK
- Android Studio (optional, for AVD Manager)
- Environment variables: `ANDROID_HOME`, `JAVA_HOME`
- USB Debugging enabled on real devices

### iOS Requirements (macOS only)
- Xcode and Xcode Command Line Tools
- iOS Simulator or real iOS device
- Carthage or CocoaPods
- WebDriverAgent
- For real devices: Valid provisioning profile and signing certificate

### SauceLabs Requirements
- SauceLabs account
- Username and Access Key
- App uploaded to SauceLabs storage

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd testing-appium
```

### 2. Install Dependencies
```bash
mvn clean install -DskipTests
```

### 3. Install Appium Server
```bash
npm install -g appium@latest
appium driver install uiautomator2
appium driver install xcuitest
```

#### 3.1 Troubleshooting Driver Installation

**Issue 1: ESM Module Error**
```
Error [ERR_REQUIRE_ESM]: require() of ES Module .../uuid/dist-note/index.js not supported
```

**Solution:**
```bash
# Uninstall and reinstall Appium
npm uninstall -g appium
npm cache clean --force
npm install -g appium

# Verify
appium --version
```

**Issue 2: Driver Version Mismatch**
```
'uiautomator2' can be installed because the server version it requires 3.0.0-rc.2
does not meet the concurrently installed one 2.x.x
```

**Solution:** Install driver versions compatible with Appium 2.x:
```bash
# Install specific driver versions compatible with Appium 2.x
appium driver install uiautomator2@2.34.1
appium driver install xcuitest@9.10.5

# Verify drivers are installed
appium driver list
```

**Verify Installation:**
```bash
# Check Appium version
appium --version

# List installed drivers
appium driver list

# Should show:
# ✔ uiautomator2@2.34.1 installed
# ✔ xcuitest@5.15.1 installed
```

### 4. Start Appium Server
```bash
appium
```
Appium server will start on `http://127.0.0.1:4723`

#### 4.1 Verifying Appium is Running

**⚠️ Important:** Opening `http://127.0.0.1:4723` in a browser will show an error message like:
```
"error": "unknown command"
"message": "The requested resource could not be found..."
```

**This is NORMAL!** Appium only accepts WebDriver protocol commands, not regular browser requests.

**✅ To verify Appium is running correctly:**

**Option 1: Check the Status Endpoint**
```bash
# Open in browser or use curl
http://127.0.0.1:4723/status

# Or via curl
curl http://127.0.0.1:4723/status
```

Expected response:
```json
{
  "value": {
    "ready": true,
    "message": "The server is ready to accept new sessions"
  }
}
```

**Option 2: Check Terminal Output**

Terminal should show:
```
[Appium] Welcome to Appium v2.x.x
[Appium] Appium REST http interface listener started on http://127.0.0.1:4723
[Appium] Available drivers:
[Appium]   - uiautomator2@2.34.1 (automationName 'UiAutomator2')
[Appium]   - xcuitest@9.10.5 (automationName 'XCUITest')
```

**Option 3: Run a Test (Best Verification)**
```bash
# Keep Appium running in one terminal
# Open a new terminal and run tests
mvn clean test -Dtest=AndroidRunner
```

#### 4.2 Creating iOS Simulators (macOS only)

To create a new iOS simulator for testing:

**Step 1: List available device types and runtimes**
```bash
# List device types
xcrun simctl list devicetypes

# List available iOS runtimes
xcrun simctl list runtimes

# List existing simulators
xcrun simctl list devices available
```

**Step 2: Create a new simulator**
```bash
# Example: Create an iPhone 16 Pro with iOS 18.6
xcrun simctl create "My iPhone 16 Pro" com.apple.CoreSimulator.SimDeviceType.iPhone-16-Pro com.apple.CoreSimulator.SimRuntime.iOS-18-6
```

**Step 3: Boot the simulator and open Simulator app**
```bash
# Boot using the UUID and open Simulator app
xcrun simctl boot <UUID> && open -a Simulator

# Or boot by device name and open Simulator app
xcrun simctl boot "My iPhone 16 Pro" && open -a Simulator
```

**Useful Commands:**
```bash
# List all simulators
xcrun simctl list devices

# Delete a simulator
xcrun simctl delete <UUID>

# Erase simulator data
xcrun simctl erase <UUID>
```

#### 4.3 Setting Up Physical Devices

To run tests on real physical devices instead of simulators/emulators:

##### iOS Physical Device Setup (macOS only)

**Step 1: Enable Developer Mode on iPhone/iPad**

For iOS 16+:
1. Connect your device to your Mac via USB
2. Open Xcode or attempt to run an app on the device
3. On your device: **Settings > Privacy & Security > Developer Mode**
4. Toggle **Developer Mode ON**
5. **Restart your device** when prompted
6. After restart, confirm you want to turn on Developer Mode
7. Enter your passcode to confirm

For iOS 15 and earlier:
- Developer mode is enabled automatically when you connect to Xcode

**Step 2: Get Device UDID**
```bash
# Connect your iPhone via USB, then run:
xcrun xctrace list devices

# Or check in Xcode: Window > Devices and Simulators
```

Output example:
```
My iPhone (18.6) (00008030-001234567890ABCD)
```

The UDID is: `00008030-001234567890ABCD`

**Step 3: Configure for Physical Device**

Edit `src/test/resources/config/local-ios.properties`:

```properties
# Platform Configuration
platformName=iOS
deviceName=My iPhone 16 Pro
platformVersion=18.6  # Match your device's iOS version
automationName=XCUITest

# Enable UDID for physical device
udid=00008030-001234567890ABCD

# App Configuration
app=apps/ios/your-app.app
bundleId=com.example.app

# For real devices with your own app, you may need:
xcodeOrgId=YOUR_TEAM_ID
xcodeSigningId=iPhone Developer
updatedWDABundleId=com.yourcompany.WebDriverAgentRunner
```

**Step 4: Trust the Computer**
- When you connect your device, a popup will appear on your iPhone
- Tap **Trust** and enter your passcode

**Step 5: Run Tests**
```bash
mvn clean test -Dtest=iOSRunner
```

##### Android Physical Device Setup

**Step 1: Enable Developer Mode & USB Debugging**

1. Open **Settings** on your Android device
2. Go to **About Phone** (or **About Device**)
3. Find **Build Number** (may be under "Software Information")
4. **Tap Build Number 7 times** rapidly
5. You'll see: **"You are now a developer!"**
6. Go back to Settings
7. Open **Developer Options** (usually under System or Advanced)
8. Enable **USB Debugging** (toggle ON)

**Step 2: Connect and Authorize**

1. Connect your device via USB
2. On your device, tap **Allow USB debugging** when prompted
3. Check "Always allow from this computer" (optional)

**Step 3: Get Device Serial/UDID**
```bash
# Verify device is connected
adb devices
```

Output example:
```
List of devices attached
R58N123456789    device
```

The UDID is: `R58N123456789`

**If you see "unauthorized":**
- Check your device screen for the authorization popup
- Tap "Allow" and try again

**Step 4: Configure for Physical Device**

Edit `src/test/resources/config/local-android.properties`:

```properties
# Platform Configuration
platformName=Android
deviceName=My Android Phone
platformVersion=14.0  # Match your device's Android version
automationName=UiAutomator2

# Enable UDID for physical device
udid=R58N123456789

# App Configuration
app=apps/android/your-app.apk
appPackage=com.example.app
appActivity=.MainActivity
```

**Step 5: Run Tests**
```bash
mvn clean test -Dtest=AndroidRunner
```

##### Physical Device Troubleshooting

**iOS Issues:**
- **"Could not connect to device"**: Unplug and reconnect, ensure device is unlocked
- **"Failed to install WebDriverAgent"**: Check code signing settings in Xcode
- **"Trust this computer?"**: Must tap "Trust" on device
- **Developer Mode disabled**: Enable in Settings > Privacy & Security

**Android Issues:**
- **Device shows "unauthorized"**: Check device for USB debugging prompt
- **Device not showing in `adb devices`**: Try different USB cable/port
- **"adb: command not found"**: Ensure Android SDK is installed and in PATH
- **Permission denied errors**: Re-enable USB debugging or reconnect device

**General Tips:**
- Keep device **unlocked and screen on** during test execution
- Disable **auto-lock/sleep** in device settings during testing
- For iOS, ensure Mac and device are on same **WiFi network** if using wireless debugging
- For Android, use **USB 2.0 ports** for better stability

### 5. Add Your Mobile App

**Important:** Appium does NOT provide APK/IPA files - you must provide your own app files for testing.

#### Using Your Own App

- Place Android APK in `apps/android/` directory
- Place iOS .app or .ipa in `apps/ios/` directory
- Update the `app` path in configuration files

#### Using Sample Apps for Learning

If you don't have an app yet and want to practice/learn, you can download sample apps:

**Appium's Official Sample Apps:**

```bash
# Create directories if they don't exist
mkdir -p apps/android apps/ios

# Download Appium's sample Android app (ApiDemos)
curl -L -o apps/android/ApiDemos-debug.apk \
  https://github.com/appium/appium/raw/master/packages/appium/sample-code/apps/ApiDemos-debug.apk

# Download Appium's sample iOS app (TestApp)
curl -L -o apps/ios/TestApp.app.zip \
  https://github.com/appium/appium/raw/master/packages/appium/sample-code/apps/TestApp.app.zip

# Unzip iOS app
cd apps/ios && unzip TestApp.app.zip && cd ../..
```

**Other Popular Sample Apps:**

- **Sauce Labs Sample Apps**: [https://github.com/saucelabs/sample-app-mobile](https://github.com/saucelabs/sample-app-mobile)
  - Cross-platform demo app with login, shopping cart features
  - Available for both Android and iOS

- **WebDriverAgent (iOS)**: [https://github.com/appium/WebDriverAgent](https://github.com/appium/WebDriverAgent)
  - iOS automation driver used by Appium

**After downloading, update your configuration:**

```properties
# For ApiDemos (Android)
app=apps/android/ApiDemos-debug.apk
appPackage=io.appium.android.apis
appActivity=.ApiDemos

# For TestApp (iOS)
app=apps/ios/TestApp.app
bundleId=io.appium.TestApp
```

#### Testing Pre-installed Apps (No APK/IPA Required)

You can also test pre-installed apps without providing APK/IPA files. See:
- **📱 [TESTING_PREINSTALLED_APPS.md](TESTING_PREINSTALLED_APPS.md)** - Test Chrome, Safari, Calculator, etc.

### 6. Configure Test Environment
Update configuration files in `src/test/resources/config/`:
- `local-android.properties` - for local Android testing
- `local-ios.properties` - for local iOS testing
- `saucelabs-android.properties` - for SauceLabs Android
- `saucelabs-ios.properties` - for SauceLabs iOS

## Configuration

### Android Configuration (`local-android.properties`)
```properties
platformName=Android
deviceName=Android Emulator
platformVersion=14.0
automationName=UiAutomator2
app=apps/android/your-app.apk
appPackage=com.example.app
appActivity=.MainActivity
```

### iOS Configuration (`local-ios.properties`)
```properties
platformName=iOS
deviceName=iPhone 15 Pro
platformVersion=17.0
automationName=XCUITest
app=apps/ios/your-app.app
bundleId=com.example.app
```

### SauceLabs Configuration
Set environment variables:
```bash
export SAUCELABS_USERNAME=your_username
export SAUCELABS_ACCESSKEY=your_access_key
```

Or update the properties files with your credentials (not recommended for security).

## Running Tests

### Prerequisites: Download Sample Apps

**Before running tests, you must download the sample apps first** (unless testing pre-installed apps):

**Download Android Sample App (ApiDemos):**
```bash
curl -L -o apps/android/ApiDemos-debug.apk \
  https://github.com/appium/appium/raw/master/packages/appium/sample-code/apps/ApiDemos-debug.apk
```

**Download iOS Sample App (TestApp):**
```bash
# Download the app
curl -L -o apps/ios/TestApp.app.zip \
  https://github.com/appium/appium/raw/master/packages/appium/sample-code/apps/TestApp.app.zip

# Unzip the app
cd apps/ios && unzip TestApp.app.zip && cd ../..
```

**Note:** These sample apps are already configured in `local-android.properties` and `local-ios.properties`. If you're using your own apps, skip these downloads and update the configuration files accordingly.

### Run All Tests
```bash
mvn clean test
```

### Run Android Tests Only
```bash
# Make sure you downloaded ApiDemos-debug.apk first (see Prerequisites above)
mvn clean test -Dtest=AndroidRunner
```

### Run iOS Tests Only
```bash
# Make sure you downloaded TestApp.app first (see Prerequisites above)
mvn clean test -Dtest=iOSRunner
```

### Run with Specific Platform
```bash
mvn clean test -Dplatform=LOCAL_ANDROID
mvn clean test -Dplatform=LOCAL_IOS
mvn clean test -Dplatform=SAUCELABS_ANDROID
mvn clean test -Dplatform=SAUCELABS_IOS
```

### Run with Tags
```bash
# Run all smoke tests
mvn clean test -Dcucumber.filter.tags="@smoke"

# Run login tests on Android only
mvn clean test -Dcucumber.filter.tags="@login and @android"

# Run only SauceDemo web tests
mvn clean test -Dplatform=LOCAL_IOS_SAFARI -Dcucumber.filter.tags="@saucedemo"

# Run all browser tests
mvn clean test -Dplatform=LOCAL_IOS_SAFARI -Dcucumber.filter.tags="@browser"
```

### Run via TestNG XML
```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testng.xml
```

### Run Browser Tests (No APK/IPA Required)

The framework supports testing web applications directly in mobile browsers without needing app files!

**Test URL:** https://saucedemo.com (pre-configured in browser configuration files)

**Run Android Chrome Browser Tests:**
```bash
# Tests will run in Chrome browser on Android emulator/device
mvn clean test -Dtest=AndroidChromeRunner
```

**Requirements for Android Chrome:**
- Android emulator or device must be running
- Chrome browser must be installed (pre-installed on most Android devices)
- No APK file needed!

**Run iOS Safari Browser Tests:**
```bash
# Run all iOS Safari tests
mvn clean test -Dtest=iOSSafariRunner

# Or use platform parameter
mvn clean test -Dplatform=LOCAL_IOS_SAFARI

# Run only SauceDemo test
mvn clean test -Dplatform=LOCAL_IOS_SAFARI -Dcucumber.filter.tags="@saucedemo"

# Run only browser-tagged tests
mvn clean test -Dplatform=LOCAL_IOS_SAFARI -Dcucumber.filter.tags="@browser"
```

**Requirements for iOS Safari:**
- iOS simulator must be booted or iOS device must be connected
- Safari is pre-installed on all iOS devices
- No IPA file needed!

**Configuration Files:**
- Android Chrome: `src/test/resources/config/local-android-chrome.properties`
- iOS Safari: `src/test/resources/config/local-ios-safari.properties`

**Change the test URL:** Edit the `browserUrl` property in the configuration files:
```properties
# In local-android-chrome.properties or local-ios-safari.properties
browserUrl=https://your-test-website.com
```

**Benefits of Browser Testing:**
- ✅ No need to build or maintain mobile apps
- ✅ Test responsive web applications
- ✅ Faster test setup and execution
- ✅ Same test automation patterns (BDD, Page Objects, etc.)
- ✅ Great for testing public websites and web apps

## Creating New Tests

### Step 1: Write Feature File
Create a new `.feature` file in `src/test/resources/features/`

```gherkin
Feature: New Feature

  @smoke
  Scenario: Test scenario
    Given I am on the screen
    When I perform an action
    Then I should see expected result
```

### Step 2: Create Page Objects
Create platform-specific page object classes:

**Android Page Object** (`src/main/java/com/appium/framework/pages/android/`)
```java
public class NewPage_Android extends BasePage {
    @AndroidFindBy(id = "com.example:id/element")
    private WebElement element;

    public NewPage_Android(AppiumDriver driver) {
        super(driver);
    }

    public void clickElement() {
        click(element, "Element Name");
    }
}
```

**iOS Page Object** (`src/main/java/com/appium/framework/pages/ios/`)
```java
public class NewPage_iOS extends BasePage {
    @iOSXCUITFindBy(accessibility = "element_id")
    private WebElement element;

    public NewPage_iOS(AppiumDriver driver) {
        super(driver);
    }

    public void clickElement() {
        click(element, "Element Name");
    }
}
```

### Step 3: Create Step Definitions
Create step definition class in `src/test/java/com/appium/test/stepdefinitions/`

```java
public class NewSteps {
    private AppiumDriver driver;
    private NewPage_Android pageAndroid;
    private NewPage_iOS pageIOS;

    @Given("I am on the screen")
    public void iAmOnTheScreen() {
        driver = DriverFactory.getDriver();
        // Initialize page objects based on platform
    }

    @When("I perform an action")
    public void iPerformAnAction() {
        // Implement action
    }

    @Then("I should see expected result")
    public void iShouldSeeExpectedResult() {
        // Verify result
    }
}
```

### Step 4: Run the Test
```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

## Locator Strategies

### Android Locators
```java
// Resource ID
@AndroidFindBy(id = "com.example:id/button")

// Accessibility ID
@AndroidFindBy(accessibility = "button_accessible_name")

// XPath
@AndroidFindBy(xpath = "//android.widget.Button[@text='Login']")

// UiAutomator
@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Submit\")")
```

### iOS Locators
```java
// Accessibility ID
@iOSXCUITFindBy(id = "button_id")
@iOSXCUITFindBy(accessibility = "button_accessible_name")

// XPath
@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Login']")

// iOS Class Chain
@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == 'Submit'`]")

// iOS Predicate String
@iOSXCUITFindBy(iOSNsPredicate = "label == 'Login' AND visible == 1")
```

### Finding Locators

**Android:**
- Use UI Automator Viewer (comes with Android SDK)
- Use Appium Inspector
- Use Chrome DevTools with WebView content

**iOS:**
- Use Appium Inspector
- Use Xcode Accessibility Inspector
- Check element hierarchy in Appium logs

## Reporting

### ExtentReports
HTML reports are generated at: `test-output/reports/extent-reports/ExtentReport.html`

Features:
- Test execution summary
- Failed test screenshots
- Step-by-step execution logs
- Test duration and status
- Dark theme support

### Cucumber Reports
Additional Cucumber reports at:
- HTML: `test-output/reports/cucumber-reports/cucumber.html`
- JSON: `test-output/reports/cucumber-reports/cucumber.json`

### Logs
Application logs are at: `test-output/logs/`
- `automation.log` - All logs
- `error.log` - Error logs only
- `debug.log` - Debug logs

## SauceLabs Integration

### 1. Upload App to SauceLabs
```bash
curl -u "$SAUCE_USERNAME:$SAUCE_ACCESS_KEY" \
  -X POST "https://api.us-west-1.saucelabs.com/v1/storage/upload" \
  -F "payload=@apps/android/your-app.apk" \
  -F "name=your-app.apk"
```

### 2. Configure Properties
Update `saucelabs-android.properties` or `saucelabs-ios.properties`:
```properties
app=storage:filename=your-app.apk
```

### 3. Run Tests
```bash
mvn clean test -Dplatform=SAUCELABS_ANDROID
```

### 4. View Results
- Check SauceLabs dashboard for video recordings
- Download logs and screenshots
- Review performance metrics

## Troubleshooting

### Common Issues

**1. "App file not found" error**
- Verify app path in configuration file
- Ensure app file exists in `apps/` directory
- Use absolute path if relative path doesn't work

**2. "Cannot connect to Appium server"**
- Verify Appium server is running: `http://127.0.0.1:4723`
- Check firewall settings
- Try restarting Appium server

**3. "Element not found" error**
- Verify locator strategy is correct
- Add explicit waits
- Check if element is in a WebView context
- Use Appium Inspector to verify locators

**4. Tests failing on real devices**
- For Android: Enable USB Debugging, verify device is authorized
- For iOS: Verify provisioning profile and code signing
- Check device is unlocked during test execution

**5. Slow test execution**
- Reduce implicit/explicit wait times
- Use specific locators (ID, Accessibility ID) over XPath
- Optimize network conditions
- Consider using simulators/emulators for faster execution

**6. iOS tests not working**
- Verify Xcode and command line tools are installed
- Check WebDriverAgent is properly installed
- For real devices, verify signing certificates
- Ensure device is trusted on the Mac

**7. Screenshots not captured**
- Verify `test-output/screenshots` directory exists
- Check disk space
- Verify driver session is active

### Debug Mode
Enable detailed logging:
```bash
mvn clean test -Dlog4j.configurationFile=src/test/resources/log4j2.xml
```

View debug logs in `test-output/logs/debug.log`

### Getting Help
- Check Appium documentation: https://appium.io/docs
- Review framework logs in `test-output/logs/`
- Use Appium Inspector for element debugging
- Check Appium server logs for driver issues

## Best Practices

1. **Use Accessibility IDs**: Most reliable locator strategy across platforms
2. **Avoid Thread.sleep()**: Use explicit waits instead
3. **Keep Page Objects Clean**: One page object per screen
4. **Write Atomic Tests**: Each scenario should be independent
5. **Tag Your Scenarios**: Use @smoke, @regression tags for better organization
6. **Handle App States**: Reset app between tests if needed
7. **Use Background Steps**: Common setup in feature file Background section
8. **Parallel Execution**: Configure TestNG for parallel test execution
9. **Screenshots on Failure**: Already configured in Hooks
10. **Regular Updates**: Keep Appium and drivers updated

## Contributing

1. Create a feature branch
2. Make your changes
3. Write/update tests
4. Ensure all tests pass
5. Submit a pull request

## License

[Specify your license]

## Contact

For questions or support, contact [Your Team/Email]
