# Quick Start Guide - Running Your First Test

This guide will walk you through testing with a real APK or IPA file, from setup to execution.

## Table of Contents
- [Prerequisites Installation](#prerequisites-installation)
- [Getting a Test App](#getting-a-test-app)
- [Android Testing Setup](#android-testing-setup)
- [iOS Testing Setup](#ios-testing-setup)
- [Finding and Updating Locators](#finding-and-updating-locators)
- [Running Your First Test](#running-your-first-test)
- [Next Steps](#next-steps)

---

## Prerequisites Installation

### Step 1: Install Java (if not already installed)
```bash
# Check if Java is installed
java -version

# Should show Java 11 or higher
# If not installed, download from: https://adoptium.net/
```

### Step 2: Install Node.js and npm

**Required Versions:**
- Node.js: 14+ (minimum), 18 or 20 LTS (recommended)
- npm: 6+ (comes bundled with Node.js)

```bash
# Download from: https://nodejs.org/
# Choose LTS version (18 or 20) for best compatibility

# Verify installation (should show Node 14+ and npm 6+)
node --version
npm --version

# Example expected output:
# v20.x.x  (Node.js)
# 10.x.x   (npm)
```

### Step 3: Install Appium
```bash
# Install Appium globally
npm install -g appium

# Verify installation
appium --version

# Install drivers
appium driver install uiautomator2
appium driver install xcuitest

# List installed drivers
appium driver list
```

### Step 4: Install Appium Inspector (for finding locators)
```bash
# Download from: https://github.com/appium/appium-inspector/releases
# Install the appropriate version for your OS
```

### Step 5: Platform-Specific Setup

#### For Android:
```bash
# Install Android Studio from: https://developer.android.com/studio

# Set environment variables (add to ~/.bashrc or ~/.zshrc on Mac/Linux, or System Environment Variables on Windows)
export ANDROID_HOME=$HOME/Library/Android/sdk  # Mac
# export ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk  # Windows
export PATH=$PATH:$ANDROID_HOME/tools
export PATH=$PATH:$ANDROID_HOME/platform-tools

# Verify
adb --version
```

#### For iOS (macOS only):
```bash
# Install Xcode from App Store

# Install Xcode Command Line Tools
xcode-select --install

# Install Carthage
brew install carthage

# Install ios-deploy
npm install -g ios-deploy

# Verify
xcrun simctl list devices
```

---

## Getting a Test App

### Option 1: Use a Sample App (Recommended for Learning)

#### Android Sample Apps:
```bash
# Download ApiDemos (excellent for learning)
curl -O https://github.com/appium/appium/raw/master/packages/appium/sample-code/apps/ApiDemos-debug.apk

# Or download Sauce Labs sample app
curl -O https://github.com/saucelabs/sample-app-mobile/releases/download/2.7.1/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk

# Move to framework
mv *.apk apps/android/
```

#### iOS Sample Apps:
```bash
# Download Sauce Labs iOS sample app
curl -O https://github.com/saucelabs/sample-app-mobile/releases/download/2.7.1/iOS.SauceLabs.Mobile.Sample.app.2.7.1.ipa

# Move to framework
mv *.ipa apps/ios/
```

### Option 2: Use Your Own App

1. Get your APK from:
   - Android Studio build output: `app/build/outputs/apk/debug/`
   - From your development team
   - From CI/CD pipeline

2. Get your IPA from:
   - Xcode Archive
   - From your development team
   - TestFlight builds

3. Place in framework:
   ```bash
   cp /path/to/your/app.apk apps/android/
   cp /path/to/your/app.ipa apps/ios/
   ```

---

## Android Testing Setup

### Step 1: Start an Android Emulator or Connect Device

**Option A: Using Android Emulator**
```bash
# List available AVDs
emulator -list-avds

# Start an emulator
emulator -avd Pixel_5_API_33 &

# Or use Android Studio: Tools > AVD Manager > Play button
```

**Option B: Using Real Device**
```bash
# Enable USB Debugging on device:
# Settings > About Phone > Tap Build Number 7 times
# Settings > Developer Options > Enable USB Debugging

# Connect device via USB and verify
adb devices
# Should show your device listed
```

### Step 2: Update Android Configuration

Edit `src/test/resources/config/local-android.properties`:

```properties
# Platform Configuration
platformName=Android
deviceName=Pixel 5           # Your device/emulator name
platformVersion=13.0         # Your Android version
automationName=UiAutomator2

# App Configuration
app=apps/android/your-app.apk              # ← Update this
appPackage=com.yourcompany.yourapp         # ← Update this
appActivity=.MainActivity                   # ← Update this

# Appium Server
appium.url=http://127.0.0.1:4723

# Wait Configuration
implicitWait=10
explicitWait=20

# Additional Capabilities
autoGrantPermissions=true
noReset=false

# For real device, add UDID
# udid=YOUR_DEVICE_UDID
```

#### Finding appPackage and appActivity:

**Method 1: Using aapt (Android Asset Packaging Tool)**
```bash
# Navigate to Android SDK build-tools directory
cd $ANDROID_HOME/build-tools/*/

# Inspect APK
./aapt dump badging /path/to/your-app.apk | grep package

# Output example:
# package: name='com.example.myapp' versionCode='1'
# launchable-activity: name='com.example.myapp.MainActivity'
```

**Method 2: Install and launch app**
```bash
# Install app
adb install /path/to/your-app.apk

# Launch app on device
# Then check the current activity
adb shell dumpsys window | grep -E 'mCurrentFocus'

# Output example:
# mCurrentFocus=Window{abc123 u0 com.example.myapp/com.example.myapp.MainActivity}
```

**Method 3: Decompile APK**
```bash
# Use APK Analyzer in Android Studio
# Right-click APK > Analyze APK > AndroidManifest.xml
```

### Step 3: Get Device Name and Version

```bash
# Get device name
adb shell getprop ro.product.model

# Get Android version
adb shell getprop ro.build.version.release

# Get device UDID (for real device)
adb devices -l
```

---

## iOS Testing Setup

### Step 1: Start iOS Simulator or Connect Device

**Option A: Using Simulator**
```bash
# List available simulators
xcrun simctl list devices

# Boot a simulator
xcrun simctl boot "iPhone 15 Pro"

# Or use Xcode: Xcode > Open Developer Tool > Simulator
```

**Option B: Using Real Device** (More Complex)
```bash
# Connect device via USB

# Get UDID
idevice_id -l
# Or: Xcode > Window > Devices and Simulators

# You'll need:
# - Valid provisioning profile
# - Developer certificate
# - Signed WebDriverAgent
```

### Step 2: Update iOS Configuration

Edit `src/test/resources/config/local-ios.properties`:

```properties
# Platform Configuration
platformName=iOS
deviceName=iPhone 15 Pro     # Your simulator/device name
platformVersion=17.0         # Your iOS version
automationName=XCUITest

# App Configuration (for simulator, use .app)
app=apps/ios/your-app.app              # ← Update this
bundleId=com.yourcompany.yourapp       # ← Update this

# Appium Server
appium.url=http://127.0.0.1:4723

# Wait Configuration
implicitWait=10
explicitWait=20

# For real device, uncomment and configure:
# udid=YOUR_DEVICE_UDID
# xcodeOrgId=YOUR_TEAM_ID
# xcodeSigningId=iPhone Developer
# updatedWDABundleId=com.yourcompany.WebDriverAgentRunner
```

#### Finding bundleId:

**Method 1: From Xcode**
```bash
# Open your project in Xcode
# Select target > General tab > Bundle Identifier
```

**Method 2: From .app file**
```bash
# Read Info.plist
/usr/libexec/PlistBuddy -c "Print :CFBundleIdentifier" /path/to/YourApp.app/Info.plist
```

**Method 3: From installed app**
```bash
# If app is installed on simulator
xcrun simctl listapps booted | grep -i "yourapp"
```

### Step 3: Get Device Name and Version

```bash
# List simulators with details
xcrun simctl list devices available

# Example output:
# iPhone 15 Pro (ABC-123-DEF) (Booted)
#     Runtime: iOS 17.0
```

---

## Finding and Updating Locators

### Using Appium Inspector

#### Step 1: Start Appium Server
```bash
# In a terminal window
appium

# Should show:
# [Appium] Welcome to Appium v2.x.x
# [Appium] Appium REST http interface listener started on http://127.0.0.1:4723
```

#### Step 2: Launch Your App on Device/Emulator

```bash
# Android
adb install apps/android/your-app.apk
adb shell am start -n com.yourapp/.MainActivity

# iOS (simulator)
xcrun simctl install booted apps/ios/your-app.app
xcrun simctl launch booted com.yourapp.bundleid
```

#### Step 3: Open Appium Inspector

1. Launch Appium Inspector
2. Configure connection:

**For Android:**
```json
{
  "platformName": "Android",
  "appium:deviceName": "Pixel 5",
  "appium:platformVersion": "13.0",
  "appium:automationName": "UiAutomator2",
  "appium:app": "/full/path/to/apps/android/your-app.apk",
  "appium:appPackage": "com.yourapp",
  "appium:appActivity": ".MainActivity"
}
```

**For iOS:**
```json
{
  "platformName": "iOS",
  "appium:deviceName": "iPhone 15 Pro",
  "appium:platformVersion": "17.0",
  "appium:automationName": "XCUITest",
  "appium:app": "/full/path/to/apps/ios/your-app.app",
  "appium:bundleId": "com.yourapp"
}
```

3. Click "Start Session"
4. Inspect elements by clicking on them
5. Copy locator strategies (id, accessibility id, xpath, etc.)

#### Step 4: Update Page Objects

Let's say you found a login button with:
- **Android**: resource-id = `com.example:id/login_button`
- **iOS**: accessibility id = `login_button`

Update your page objects:

**LoginPage_Android.java:**
```java
@AndroidFindBy(id = "com.example:id/login_button")  // ← Update this
private WebElement loginButton;
```

**LoginPage_iOS.java:**
```java
@iOSXCUITFindBy(accessibility = "login_button")  // ← Update this
private WebElement loginButton;
```

### Alternative: Using Platform Tools (Without Inspector)

#### Android - UI Automator Viewer
```bash
# Take a UI dump
adb shell uiautomator dump

# Pull the dump file
adb pull /sdcard/window_dump.xml

# Open with UI Automator Viewer (comes with Android SDK)
# $ANDROID_HOME/tools/bin/uiautomatorviewer
```

#### iOS - Accessibility Inspector
```bash
# Open Xcode
# Xcode > Open Developer Tool > Accessibility Inspector
# Select your simulator/device
# Inspect elements
```

---

## Running Your First Test

### Step 1: Start Appium Server

```bash
# In a terminal window
appium

# Keep this running in the background
```

### Step 2: Compile the Framework

```bash
# Navigate to project root
cd /path/to/testing-appium

# Compile
mvn clean compile
```

### Step 3: Run Tests

**Option 1: Run All Android Tests**
```bash
mvn clean test -Dtest=AndroidRunner
```

**Option 2: Run Specific Scenario**
```bash
mvn clean test -Dtest=AndroidRunner -Dcucumber.filter.tags="@smoke"
```

**Option 3: Run with TestNG XML**
```bash
mvn clean test
```

**Option 4: Run from IDE**
- Open `AndroidRunner.java` in IntelliJ/Eclipse
- Right-click > Run As > TestNG Test

### Step 4: View Results

After test execution:

1. **ExtentReports:**
   ```bash
   # Open in browser
   open test-output/reports/extent-reports/ExtentReport.html
   ```

2. **Console Logs:**
   - Check terminal output for real-time logs

3. **Screenshots (if test failed):**
   ```bash
   ls test-output/screenshots/
   ```

4. **Log Files:**
   ```bash
   cat test-output/logs/automation.log
   ```

---

## Troubleshooting First Run

### Common Issues:

#### 1. "App file not found"
```bash
# Verify file exists
ls -la apps/android/your-app.apk

# Use absolute path in config
app=/absolute/path/to/apps/android/your-app.apk
```

#### 2. "Cannot connect to Appium server"
```bash
# Check Appium is running
curl http://127.0.0.1:4723/status

# Restart Appium
pkill -f appium
appium
```

#### 3. "Element not found"
```bash
# Your locators need updating!
# Use Appium Inspector to find correct locators
# Update page objects with actual locators from your app
```

#### 4. "Session creation failed"
```bash
# Check device is connected
adb devices        # Android
xcrun simctl list  # iOS

# Check app can install manually
adb install -r apps/android/your-app.apk  # Android
xcrun simctl install booted apps/ios/your-app.app  # iOS
```

#### 5. "App crashes immediately"
```bash
# Check app logs
adb logcat        # Android
xcrun simctl spawn booted log stream --predicate 'process == "YourApp"'  # iOS

# Check app permissions
# Update autoGrantPermissions=true in config
```

---

## Next Steps

### 1. Update All Locators (Most Important!)

The framework currently has **placeholder locators**. You need to:

1. ✅ Use Appium Inspector to find actual element locators
2. ✅ Update `LoginPage_Android.java` with real locators
3. ✅ Update `LoginPage_iOS.java` with real locators
4. ✅ Update `HomePage_Android.java` with real locators
5. ✅ Update `HomePage_iOS.java` with real locators

### 2. Create More Page Objects

For each screen in your app:
```bash
# Create new page object files
touch src/main/java/com/appium/framework/pages/android/NewScreen_Android.java
touch src/main/java/com/appium/framework/pages/ios/NewScreen_iOS.java
```

Use the existing page objects as templates.

### 3. Write More Feature Files

```bash
# Create new feature file
touch src/test/resources/features/NewFeature.feature
```

Example:
```gherkin
Feature: Product Search
  @smoke
  Scenario: Search for a product
    Given I am on the home screen
    When I enter "iPhone" in the search field
    And I click the search button
    Then I should see search results
    And the results should contain "iPhone"
```

### 4. Implement Step Definitions

```bash
# Create new step definition file
touch src/test/java/com/appium/test/stepdefinitions/SearchSteps.java
```

### 5. Set Up CI/CD Integration

**GitHub Actions Example:**
```yaml
name: Mobile Tests

on: [push, pull_request]

jobs:
  android-tests:
    runs-on: macos-latest
    steps:
      - uses: actions/checkout@v3
      - uses: actions/setup-java@v3
        with:
          java-version: '11'
      - name: Install Appium
        run: |
          npm install -g appium
          appium driver install uiautomator2
      - name: Run Android Tests
        run: mvn clean test -Dtest=AndroidRunner
```

### 6. Cloud Testing Setup (SauceLabs)

```bash
# Set credentials
export SAUCELABS_USERNAME=your_username
export SAUCELABS_ACCESSKEY=your_access_key

# Upload app to SauceLabs
curl -u "$SAUCELABS_USERNAME:$SAUCELABS_ACCESSKEY" \
  -X POST "https://api.us-west-1.saucelabs.com/v1/storage/upload" \
  -F "payload=@apps/android/your-app.apk" \
  -F "name=your-app.apk"

# Update config
# src/test/resources/config/saucelabs-android.properties
app=storage:filename=your-app.apk

# Run tests on SauceLabs
mvn clean test -Dplatform=SAUCELABS_ANDROID
```

### 7. Add More Test Types

- **Performance Tests**: Monitor app performance
- **Accessibility Tests**: Validate accessibility features
- **Visual Tests**: Screenshot comparison
- **API Tests**: Backend validation alongside UI tests

### 8. Optimize Tests

- Add custom wait strategies
- Implement retry mechanisms
- Add test data management
- Create test fixtures
- Add parallel execution configuration

### 9. Enhance Reporting

- Add custom ExtentReports listeners
- Integrate with test management tools
- Add Slack/email notifications
- Create test dashboards

### 10. Team Collaboration

- Document your test cases
- Create test data guidelines
- Set up code review process
- Create contribution guidelines

---

## Quick Reference Commands

```bash
# Start Appium
appium

# Check connected devices
adb devices                          # Android
xcrun simctl list devices available  # iOS

# Install app
adb install -r app.apk              # Android
xcrun simctl install booted app.app  # iOS

# Run tests
mvn clean test -Dtest=AndroidRunner
mvn clean test -Dtest=iOSRunner

# View report
open test-output/reports/extent-reports/ExtentReport.html

# Clean build
mvn clean

# Check logs
tail -f test-output/logs/automation.log
```

---

## Sample Test Execution Flow

```
1. Start Appium Server (Terminal 1)
   └─> appium

2. Prepare Device/Emulator (Terminal 2)
   └─> adb devices  OR  xcrun simctl list devices

3. Run Tests (Terminal 2)
   └─> mvn clean test -Dtest=AndroidRunner

4. Watch Execution
   └─> See app launch on device
   └─> See test steps in console
   └─> See logs in real-time

5. Check Results
   └─> Open ExtentReport.html
   └─> Review screenshots (if any failures)
   └─> Check logs for details

6. Iterate
   └─> Fix locators if needed
   └─> Update test scenarios
   └─> Re-run tests
```

---

## Tips for Success

1. **Start Small**: Test one scenario with one screen first
2. **Use Sample Apps**: Practice with ApiDemos or Sauce Labs apps
3. **Inspect First**: Always use Appium Inspector before writing tests
4. **Use Stable Locators**: Prefer ID and Accessibility ID over XPath
5. **Add Explicit Waits**: Don't rely only on implicit waits
6. **Test Locally First**: Debug on local devices before cloud
7. **Version Control**: Commit working tests frequently
8. **Read Logs**: Console logs tell you exactly what's happening
9. **Take Screenshots**: Add screenshots to understand test flow
10. **Ask for Help**: Use Appium community forums and GitHub issues

---

## Resources

- **Appium Docs**: https://appium.io/docs
- **Sample Apps**: https://github.com/appium/appium/tree/master/packages/appium/sample-code/apps
- **Appium Inspector**: https://github.com/appium/appium-inspector
- **Community Forum**: https://discuss.appium.io/
- **Stack Overflow**: https://stackoverflow.com/questions/tagged/appium

---

## You're Ready! 🚀

You now have everything you need to:
1. ✅ Set up your environment
2. ✅ Get a test app
3. ✅ Configure the framework
4. ✅ Find locators
5. ✅ Run your first test

**Next command to run:**
```bash
# Start here!
appium
```

Good luck with your mobile test automation journey!
