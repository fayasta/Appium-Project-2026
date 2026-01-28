# Testing Pre-Installed Apps (No APK/IPA Required!)

Learn Appium by testing apps that are already on your device - no need to build or download APK/IPA files!

## Table of Contents
- [Why Test Pre-Installed Apps?](#why-test-pre-installed-apps)
- [How It Works](#how-it-works)
- [Quick Start with Chrome](#quick-start-with-chrome)
- [Finding App Package/Bundle IDs](#finding-app-packagebundle-ids)
- [Common Apps Reference](#common-apps-reference)
- [Step-by-Step Tutorial](#step-by-step-tutorial)
- [Creating Your First Test](#creating-your-first-test)
- [Troubleshooting](#troubleshooting)

---

## Why Test Pre-Installed Apps?

Testing pre-installed apps is **perfect** for:

✅ **Learning Appium** - Start immediately without building apps
✅ **Quick setup** - No need to obtain APK/IPA files
✅ **Practice locator strategies** - Real apps to inspect
✅ **Testing system apps** - Validate device functionality
✅ **Testing installed apps** - Apps from Play Store/App Store

**You can literally start testing in 5 minutes!**

---

## How It Works

### The Key Difference

**With APK/IPA (What you've seen so far):**
```properties
app=apps/android/my-app.apk  ← Appium installs this
appPackage=com.example.app
appActivity=.MainActivity
```

**Without APK/IPA (Pre-installed apps):**
```properties
# NO 'app' capability!
appPackage=com.android.chrome  ← Appium launches this directly
appActivity=com.google.android.apps.chrome.Main
```

### What Appium Does

**With APK/IPA:**
1. Appium installs the app
2. Appium launches the app
3. Tests run

**Without APK/IPA (Pre-installed):**
1. Appium finds the installed app (by package/bundle ID)
2. Appium launches the app
3. Tests run

**Same testing process, just skips the installation step!**

---

## Quick Start with Chrome

The fastest way to get started - test Chrome in 5 minutes!

### Android - Chrome Browser

**Step 1: Make sure Chrome is installed**
```bash
# Check if Chrome is installed
adb shell pm list packages | grep chrome

# If not installed, install from Play Store or:
adb install /path/to/chrome.apk
```

**Step 2: Use the configuration file**

The framework already has this file: `src/test/resources/config/local-android-chrome.properties`

```properties
platformName=Android
deviceName=Android Emulator
automationName=UiAutomator2

# These are the key lines - no APK needed!
appPackage=com.android.chrome
appActivity=com.google.android.apps.chrome.Main

appium.url=http://127.0.0.1:4723
```

**Step 3: Update your test runner**

Create a simple test or modify `AndroidRunner.java`:

```java
@BeforeClass(alwaysRun = true)
public void setUp() {
    // Use Chrome configuration
    System.setProperty("config.file", "local-android-chrome");

    String platform = System.getProperty("platform", "LOCAL_ANDROID");
    PlatformType platformType = PlatformType.valueOf(platform);
    Hooks.setPlatformType(platformType);
}
```

**Step 4: Run!**

```bash
# Start Appium
appium

# In another terminal
mvn clean test -Dtest=AndroidRunner
```

Chrome will launch on your device/emulator! 🎉

### iOS - Safari Browser

**Step 1: Safari is pre-installed on all iOS devices**

No installation needed!

**Step 2: Use the configuration file**

The framework already has: `src/test/resources/config/local-ios-safari.properties`

```properties
platformName=iOS
deviceName=iPhone 15 Pro
automationName=XCUITest

# Just the bundle ID - no IPA needed!
bundleId=com.apple.mobilesafari

appium.url=http://127.0.0.1:4723
```

**Step 3: Run!**

```bash
# Start Appium
appium

# In another terminal
mvn clean test -Dtest=iOSRunner
```

Safari will launch! 🎉

---

## Finding App Package/Bundle IDs

### Android - Finding Package Names

#### Method 1: List all packages
```bash
# List all installed packages
adb shell pm list packages

# Filter by name
adb shell pm list packages | grep google
adb shell pm list packages | grep chrome
```

#### Method 2: Check currently running app
```bash
# Launch the app manually on your device
# Then run:
adb shell dumpsys window | grep -E 'mCurrentFocus'

# Output example:
# mCurrentFocus=Window{abc123 u0 com.android.chrome/com.google.android.apps.chrome.Main}
#                                ↑ Package Name           ↑ Activity
```

#### Method 3: Using Appium Inspector
1. Launch any app on device
2. Open Appium Inspector
3. Start session without `app` capability
4. Inspector shows package and activity!

#### Method 4: Look at Play Store URL
```
https://play.google.com/store/apps/details?id=com.spotify.music
                                               ↑ This is the package name!
```

### Android - Finding Main Activity

```bash
# Method 1: Dump package info
adb shell dumpsys package com.android.chrome | grep -A 1 "android.intent.action.MAIN"

# Method 2: Try launching and watch logcat
adb shell am start com.android.chrome
adb logcat | grep "Start proc"

# Method 3: Common patterns
# Often: com.package.name/.MainActivity
# Or: com.package.name/.activities.MainActivity
# Or: com.package.name.MainActivity
```

### iOS - Finding Bundle IDs

#### Method 1: List installed apps
```bash
# On simulator
xcrun simctl listapps booted

# Returns JSON with bundle IDs
```

#### Method 2: Common system apps
Most system apps follow pattern: `com.apple.[appname]`

```
Safari:    com.apple.mobilesafari
Maps:      com.apple.Maps
Settings:  com.apple.Preferences
Photos:    com.apple.mobileslideshow
```

#### Method 3: From App Store URL
```
https://apps.apple.com/app/spotify-music/id324684580
# Check app details, bundle ID is usually shown
```

#### Method 4: If you have the IPA
```bash
# Extract and read Info.plist
unzip app.ipa
/usr/libexec/PlistBuddy -c "Print :CFBundleIdentifier" Payload/YourApp.app/Info.plist
```

---

## Common Apps Reference

### Android System & Google Apps

```properties
# Chrome Browser
appPackage=com.android.chrome
appActivity=com.google.android.apps.chrome.Main

# Gmail
appPackage=com.google.android.gm
appActivity=.ConversationListActivityGmail

# Google Maps
appPackage=com.google.android.apps.maps
appActivity=com.google.android.maps.MapsActivity

# Calculator
appPackage=com.google.android.calculator
appActivity=com.android.calculator2.Calculator

# Settings
appPackage=com.android.settings
appActivity=.Settings

# Play Store
appPackage=com.android.vending
appActivity=.AssetBrowserActivity

# YouTube
appPackage=com.google.android.youtube
appActivity=.HomeActivity

# Contacts
appPackage=com.android.contacts
appActivity=.activities.PeopleActivity

# Camera
appPackage=com.android.camera2
appActivity=.CameraActivity

# Phone/Dialer
appPackage=com.android.dialer
appActivity=.DialtactsActivity

# Messages
appPackage=com.google.android.apps.messaging
appActivity=.ui.ConversationListActivity

# Clock
appPackage=com.google.android.deskclock
appActivity=.DeskClock
```

### iOS System Apps

```properties
# Safari
bundleId=com.apple.mobilesafari

# Settings
bundleId=com.apple.Preferences

# Maps
bundleId=com.apple.Maps

# Calendar
bundleId=com.apple.mobilecal

# Photos
bundleId=com.apple.mobileslideshow

# App Store
bundleId=com.apple.AppStore

# Notes
bundleId=com.apple.mobilenotes

# Contacts
bundleId=com.apple.MobileAddressBook

# Weather
bundleId=com.apple.weather

# Clock
bundleId=com.apple.mobiletimer

# Reminders
bundleId=com.apple.reminders

# Calculator
bundleId=com.apple.calculator
```

### Popular Third-Party Apps

**Android:**
```properties
# WhatsApp
appPackage=com.whatsapp
appActivity=.HomeActivity

# Facebook
appPackage=com.facebook.katana
appActivity=.LoginActivity

# Instagram
appPackage=com.instagram.android
appActivity=.activity.MainTabActivity

# Spotify
appPackage=com.spotify.music
appActivity=.MainActivity

# Twitter/X
appPackage=com.twitter.android
appActivity=.StartActivity
```

**iOS:**
```properties
# WhatsApp
bundleId=net.whatsapp.WhatsApp

# Facebook
bundleId=com.facebook.Facebook

# Instagram
bundleId=com.burbn.instagram

# Spotify
bundleId=com.spotify.client

# Twitter/X
bundleId=com.atebits.Tweetie2
```

---

## Step-by-Step Tutorial

Let's create a complete test for Chrome browser!

### Step 1: Setup (5 minutes)

```bash
# Make sure device is connected
adb devices

# Make sure Chrome is installed
adb shell pm list packages | grep chrome

# Start Appium
appium
```

### Step 2: Create Configuration File

Already done! Use: `src/test/resources/config/local-android-chrome.properties`

### Step 3: Update DriverFactory to support config selection

Your `ConfigReader` already handles this! Just make sure the constructor receives the right config:

```java
// In your tests, you can load different config by changing PlatformType
// or creating a new enum value for Chrome
```

**Quick way for testing:** Temporarily modify `local-android.properties`:

```properties
# Comment out the 'app' line
# app=apps/android/your-app.apk

# Add Chrome details
appPackage=com.android.chrome
appActivity=com.google.android.apps.chrome.Main
```

### Step 4: Inspect Chrome with Appium Inspector

```json
{
  "platformName": "Android",
  "appium:deviceName": "Android Emulator",
  "appium:platformVersion": "13.0",
  "appium:automationName": "UiAutomator2",
  "appium:appPackage": "com.android.chrome",
  "appium:appActivity": "com.google.android.apps.chrome.Main"
}
```

Click "Start Session" - Chrome will launch!

### Step 5: Find Locators

Some common Chrome elements:

```java
// URL bar
@AndroidFindBy(id = "com.android.chrome:id/url_bar")

// Search box
@AndroidFindBy(id = "com.android.chrome:id/search_box_text")

// Menu button
@AndroidFindBy(accessibility = "More options")

// New tab button
@AndroidFindBy(id = "com.android.chrome:id/new_tab_button")

// Back button
@AndroidFindBy(accessibility = "Navigate up")
```

### Step 6: Create Simple Test

Create `ChromeTest.feature`:

```gherkin
Feature: Chrome Browser
  @chrome
  Scenario: Open Chrome and search
    Given Chrome browser is open
    When I tap the URL bar
    And I enter "appium.io"
    And I press enter
    Then I should see the Appium website
```

### Step 7: Run Test

```bash
mvn clean test -Dtest=AndroidRunner -Dcucumber.filter.tags="@chrome"
```

---

## Creating Your First Test

### Complete Example - Testing Calculator App

**1. Configuration:**

`local-android-calculator.properties`:
```properties
platformName=Android
deviceName=Android Emulator
automationName=UiAutomator2

appPackage=com.google.android.calculator
appActivity=com.android.calculator2.Calculator

appium.url=http://127.0.0.1:4723
implicitWait=10
explicitWait=20
```

**2. Page Object:**

`CalculatorPage_Android.java`:
```java
public class CalculatorPage_Android extends BasePage {

    @AndroidFindBy(id = "com.google.android.calculator:id/digit_2")
    private WebElement digit2Button;

    @AndroidFindBy(id = "com.google.android.calculator:id/op_add")
    private WebElement plusButton;

    @AndroidFindBy(id = "com.google.android.calculator:id/eq")
    private WebElement equalsButton;

    @AndroidFindBy(id = "com.google.android.calculator:id/result_final")
    private WebElement resultField;

    public CalculatorPage_Android(AppiumDriver driver) {
        super(driver);
    }

    public void clickDigit2() {
        click(digit2Button, "Digit 2");
    }

    public void clickPlus() {
        click(plusButton, "Plus");
    }

    public void clickEquals() {
        click(equalsButton, "Equals");
    }

    public String getResult() {
        return getText(resultField, "Result");
    }
}
```

**3. Feature File:**

`Calculator.feature`:
```gherkin
Feature: Calculator App
  @calculator
  Scenario: Add two numbers
    Given I open the calculator
    When I press digit 2
    And I press plus
    And I press digit 2
    And I press equals
    Then the result should be "4"
```

**4. Step Definitions:**

```java
public class CalculatorSteps {
    private CalculatorPage_Android calculatorPage;

    @Given("I open the calculator")
    public void iOpenCalculator() {
        AppiumDriver driver = DriverFactory.getDriver();
        calculatorPage = new CalculatorPage_Android(driver);
    }

    @When("I press digit 2")
    public void iPressDigit2() {
        calculatorPage.clickDigit2();
    }

    @When("I press plus")
    public void iPressPlus() {
        calculatorPage.clickPlus();
    }

    @When("I press equals")
    public void iPressEquals() {
        calculatorPage.clickEquals();
    }

    @Then("the result should be {string}")
    public void theResultShouldBe(String expectedResult) {
        String actual = calculatorPage.getResult();
        Assert.assertEquals(actual, expectedResult);
    }
}
```

**5. Run:**
```bash
mvn clean test -Dtest=AndroidRunner -Dcucumber.filter.tags="@calculator"
```

---

## Troubleshooting

### Issue: "App not installed"

```bash
# Check if app is really installed
adb shell pm list packages | grep [app-name]

# If not, install it
# For system apps, they should already be there
# For Play Store apps, install via Play Store first
```

### Issue: "Activity not found"

```bash
# Verify the activity name
adb shell dumpsys package [package-name] | grep -A 1 MAIN

# Try launching manually to verify
adb shell am start [package-name]/[activity-name]
```

### Issue: "Session not created"

```bash
# Check Appium server logs
# Make sure:
# 1. Appium is running
# 2. Device is connected (adb devices)
# 3. Package and activity names are correct
```

### Issue: "App crashes immediately"

```bash
# Check app logs
adb logcat | grep [package-name]

# Try launching app manually first
adb shell am start [package-name]/[activity-name]

# If it works manually but not via Appium, check capabilities
```

### Issue: "Elements not found"

```bash
# Use Appium Inspector to find correct locators
# Pre-installed apps may have different resource IDs than expected
# System apps may require special permissions
```

---

## Benefits of Testing Pre-Installed Apps

### For Learning:
✅ **Immediate start** - No build setup needed
✅ **Real-world apps** - Complex UI to practice with
✅ **Various scenarios** - Different app types (browser, calculator, etc.)
✅ **No maintenance** - Apps are always available

### For Actual Testing:
✅ **System integration** - Test how your app interacts with system apps
✅ **Deep linking** - Test opening URLs in Chrome
✅ **Sharing** - Test sharing to WhatsApp, etc.
✅ **Permissions** - Test permission dialogs
✅ **Settings** - Test app settings integration

---

## Next Steps

1. **Start with Calculator** - Simplest app, easy to automate
2. **Try Chrome** - Practice web automation in mobile browser
3. **Test Settings** - Learn to navigate system UI
4. **Your own app** - Apply what you learned to your APK

---

## Quick Commands Reference

```bash
# Android - List packages
adb shell pm list packages | grep [name]

# Android - Find current app
adb shell dumpsys window | grep mCurrentFocus

# Android - Launch app
adb shell am start [package]/[activity]

# iOS - List apps on simulator
xcrun simctl listapps booted

# iOS - Launch app
xcrun simctl launch booted [bundleId]

# Start Appium Inspector with pre-installed app
# Just use appPackage/bundleId instead of 'app' capability!
```

---

## Summary

**You DON'T need an APK or IPA to start testing with Appium!**

Just use:
- **Android**: `appPackage` + `appActivity`
- **iOS**: `bundleId`

**Configuration files created for you:**
- ✅ `local-android-chrome.properties`
- ✅ `local-ios-safari.properties`

**Ready to test Chrome right now:**
```bash
appium
# In another terminal:
mvn clean test -Dtest=AndroidRunner
```

Happy testing! 🚀
