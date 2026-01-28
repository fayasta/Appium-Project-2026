# macOS Setup Guide for Appium Framework

This guide provides **macOS-specific** setup instructions, clarifying any differences from the general documentation.

## Table of Contents
- [System Requirements](#system-requirements)
- [macOS-Specific Considerations](#macos-specific-considerations)
- [Step-by-Step Setup](#step-by-step-setup)
- [Environment Variables](#environment-variables)
- [iOS Testing Prerequisites](#ios-testing-prerequisites)
- [Troubleshooting macOS Issues](#troubleshooting-macos-issues)
- [Quick Reference Commands](#quick-reference-commands)

---

## System Requirements

### Minimum Requirements
- **macOS**: 12.0 (Monterey) or later
- **Processor**: Intel or Apple Silicon (M1/M2/M3)
- **RAM**: 8GB minimum, 16GB recommended
- **Disk Space**: 20GB free space

### Recommended Versions
- macOS 13 (Ventura) or later
- Xcode 14.3 or later
- Java 11 or 17 (LTS versions)

---

## macOS-Specific Considerations

### What macOS Has That Windows/Linux Don't:

✅ **Xcode** - Required for iOS testing
✅ **iOS Simulator** - Test iOS apps without physical device
✅ **Homebrew** - Easiest package manager for macOS
✅ **Built-in Terminal** - Bash/Zsh already installed
✅ **Native iOS Development** - Only platform that can test iOS

### Key Differences from Windows:

| Feature | macOS | Windows |
|---------|-------|---------|
| Package Manager | Homebrew (`brew`) | Chocolatey/Scoop (optional) |
| Shell | Zsh (default) / Bash | PowerShell / CMD |
| iOS Testing | ✅ Yes | ❌ No |
| Android Testing | ✅ Yes | ✅ Yes |
| Path Separator | `/` (forward slash) | `\` (backslash) |
| Home Directory | `/Users/username` | `C:\Users\username` |
| Environment Variables | `~/.zshrc` or `~/.bash_profile` | System Properties |

---

## Step-by-Step Setup

### Step 1: Install Homebrew (macOS Package Manager)

```bash
# Install Homebrew (if not already installed)
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Verify installation
brew --version
```

### Step 2: Install Java (JDK 11 or 17)

```bash
# Option 1: Using Homebrew (Recommended)
brew install openjdk@11

# For Apple Silicon (M1/M2/M3), add to PATH
sudo ln -sfn /opt/homebrew/opt/openjdk@11/libexec/openjdk.jdk /Library/Java/JavaVirtualMachines/openjdk-11.jdk

# For Intel Macs
sudo ln -sfn /usr/local/opt/openjdk@11/libexec/openjdk.jdk /Library/Java/JavaVirtualMachines/openjdk-11.jdk

# Verify
java -version
```

**Alternative - Download from Adoptium:**
```bash
# Download from: https://adoptium.net/
# Choose macOS installer (.pkg)
# Install and follow prompts
```

### Step 3: Install Node.js and npm

**Required Versions:**
- Node.js: 14+ (minimum), 18 or 20 LTS (recommended)
- npm: 6+ (comes bundled with Node.js)

```bash
# Option 1: Using Homebrew (Recommended)
brew install node

# Verify versions (should show Node 14+ and npm 6+)
node --version
npm --version

# Option 2: Download from nodejs.org
# https://nodejs.org/en/download/
# Choose macOS installer (.pkg)
# Download LTS version (18 or 20) for best compatibility
```

### Step 4: Install Appium

```bash
# Install Appium globally via npm
npm install -g appium

# Verify installation
appium --version

# Install drivers
appium driver install uiautomator2
appium driver install xcuitest

# Verify drivers
appium driver list
```

### Step 5: Install Appium Inspector

```bash
# Download from: https://github.com/appium/appium-inspector/releases
# Look for: Appium-Inspector-mac-{version}.dmg

# Or install via Homebrew
brew install --cask appium-inspector

# Launch
open -a "Appium Inspector"
```

### Step 6: Install Android Studio (for Android testing)

```bash
# Option 1: Download from website
# https://developer.android.com/studio
# Download: android-studio-{version}-mac.dmg or .zip

# Option 2: Via Homebrew
brew install --cask android-studio

# Launch Android Studio
open -a "Android Studio"

# Follow setup wizard:
# 1. Install Android SDK
# 2. Install Android SDK Platform-Tools
# 3. Create a virtual device (AVD)
```

**Important for Apple Silicon (M1/M2/M3):**
```bash
# When creating AVDs, use ARM64 images
# Look for: "ARM 64 v8a" system images
# NOT "x86_64" images (those are for Intel)
```

### Step 7: Install Xcode (for iOS testing)

```bash
# Option 1: From App Store (Recommended)
# 1. Open App Store
# 2. Search "Xcode"
# 3. Click "Get" or "Install"
# 4. Wait... (it's large, ~10-15GB)

# Option 2: From Apple Developer
# https://developer.apple.com/xcode/

# After installation, install Command Line Tools
xcode-select --install

# Accept Xcode license
sudo xcodebuild -license accept

# Verify
xcodebuild -version
xcrun simctl list devices
```

### Step 8: Install Additional iOS Tools

```bash
# Install Carthage (dependency manager)
brew install carthage

# Install ios-deploy (for real devices)
npm install -g ios-deploy

# Install libimobiledevice (device communication)
brew install libimobiledevice

# Install ideviceinstaller (app installation)
brew install ideviceinstaller

# Verify
carthage version
ios-deploy --version
idevice_id --version
```

### Step 9: Install Maven

```bash
# Install via Homebrew
brew install maven

# Verify
mvn --version
```

### Step 10: Install Git (usually pre-installed)

```bash
# Check if installed
git --version

# If not installed
brew install git
```

---

## Environment Variables

### macOS Shell Configuration

**macOS Catalina (10.15) and later use Zsh by default.**

```bash
# Check your shell
echo $SHELL

# Output:
# /bin/zsh  (most macOS users)
# or
# /bin/bash (if you changed it)
```

### Setting Environment Variables

**For Zsh (default on modern macOS):**

```bash
# Open Zsh configuration file
nano ~/.zshrc

# Or use your preferred editor
code ~/.zshrc  # VS Code
vim ~/.zshrc   # Vim
```

**Add these lines:**

```bash
# Java Home
export JAVA_HOME=$(/usr/libexec/java_home -v 11)

# Android SDK (Intel Mac)
export ANDROID_HOME=$HOME/Library/Android/sdk

# Android SDK (Apple Silicon - if using default location)
export ANDROID_HOME=$HOME/Library/Android/sdk

# Add to PATH
export PATH=$PATH:$ANDROID_HOME/emulator
export PATH=$PATH:$ANDROID_HOME/platform-tools
export PATH=$PATH:$ANDROID_HOME/tools
export PATH=$PATH:$ANDROID_HOME/tools/bin

# Optional: Add Maven
export PATH=$PATH:/opt/homebrew/bin  # Apple Silicon
# or
export PATH=$PATH:/usr/local/bin      # Intel Mac
```

**Save and reload:**
```bash
# Save the file (Ctrl+X, then Y, then Enter if using nano)

# Reload configuration
source ~/.zshrc

# Verify
echo $JAVA_HOME
echo $ANDROID_HOME
adb --version
```

**For Bash (if you're using it):**

```bash
# Edit bash profile
nano ~/.bash_profile

# Add the same environment variables as above

# Reload
source ~/.bash_profile
```

### Finding Java Home

```bash
# Find Java installation path
/usr/libexec/java_home

# Find specific version
/usr/libexec/java_home -v 11

# List all installed versions
/usr/libexec/java_home -V
```

---

## iOS Testing Prerequisites

### 1. Install Xcode (Already covered in Step 7)

### 2. Set Up iOS Simulator

```bash
# List available simulators
xcrun simctl list devices available

# Create a new simulator (optional)
xcrun simctl create "iPhone 15 Pro Test" "iPhone 15 Pro" "iOS-17.0"

# Boot a simulator
xcrun simctl boot "iPhone 15 Pro"

# Or use Xcode:
# Xcode > Open Developer Tool > Simulator
```

### 3. Install WebDriverAgent (Automatic on first run)

Appium will automatically:
1. Build WebDriverAgent
2. Sign with your Apple ID
3. Install on simulator/device

**For real devices, you need:**
- Apple Developer Account (free or paid)
- Valid provisioning profile
- Code signing identity

### 4. Testing on Real iOS Device

```bash
# Connect device via USB

# Trust the computer on device
# (Dialog appears on device)

# Check device is connected
idevice_id -l

# Get device UDID
idevice_id -l

# Check device info
ideviceinfo
```

**For real device testing, update your config:**
```properties
# Add to local-ios.properties
udid=YOUR_DEVICE_UDID_HERE
xcodeOrgId=YOUR_TEAM_ID
xcodeSigningId=iPhone Developer
updatedWDABundleId=com.yourcompany.WebDriverAgentRunner
```

---

## Troubleshooting macOS Issues

### Issue 1: "xcrun: error: invalid active developer path"

**Solution:**
```bash
# Install Xcode Command Line Tools
xcode-select --install

# If already installed, reset path
sudo xcode-select --reset

# Set path manually
sudo xcode-select --switch /Applications/Xcode.app/Contents/Developer
```

### Issue 2: "command not found: brew"

**Solution:**
```bash
# Check if Homebrew is installed
which brew

# If not found, install Homebrew
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# For Apple Silicon, add to PATH
echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> ~/.zshrc
source ~/.zshrc
```

### Issue 3: Android emulator not starting

**Solution for Apple Silicon (M1/M2/M3):**
```bash
# Make sure you're using ARM64 images
# In Android Studio AVD Manager:
# 1. Select ARM-based system image
# 2. NOT x86_64 images

# If emulator is slow, enable hardware acceleration
# System Preferences > Security & Privacy > Privacy >
# Developer Tools > Add Android Studio
```

### Issue 4: Permission denied errors

**Solution:**
```bash
# Fix npm permissions
sudo chown -R $(whoami) ~/.npm
sudo chown -R $(whoami) /usr/local/lib/node_modules

# Or use n or nvm to manage Node versions
brew install n
sudo n latest
```

### Issue 5: "ANDROID_HOME not set"

**Solution:**
```bash
# Find Android SDK location
echo $ANDROID_HOME

# If empty, check default locations:
ls ~/Library/Android/sdk
# or
ls ~/Android/sdk

# Add to ~/.zshrc
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools

# Reload
source ~/.zshrc
```

### Issue 6: iOS Simulator not found

**Solution:**
```bash
# List available simulators
xcrun simctl list devices

# Check Xcode version
xcodebuild -version

# Reset simulators (if needed)
xcrun simctl erase all

# Download additional simulators:
# Xcode > Preferences > Components > Simulators
```

### Issue 7: WebDriverAgent build fails

**Solution:**
```bash
# Check Xcode is properly installed
xcode-select -p

# Update Appium XCUITest driver
appium driver update xcuitest

# Manually build WebDriverAgent (if needed)
cd ~/.appium/node_modules/appium-xcuitest-driver/node_modules/appium-webdriveragent
./Scripts/bootstrap.sh

# Open in Xcode and build
open WebDriverAgent.xcodeproj
```

### Issue 8: "Cannot verify developer" on real device

**Solution:**
```bash
# On iOS device:
# Settings > General > VPN & Device Management
# Trust the developer certificate
```

---

## Quick Reference Commands

### System Information
```bash
# macOS version
sw_vers

# Processor type (Intel or Apple Silicon)
uname -m
# Output: x86_64 (Intel) or arm64 (Apple Silicon)

# Installed software versions
brew list --versions
```

### Java
```bash
# Java version
java -version

# Java home
/usr/libexec/java_home

# List all Java versions
/usr/libexec/java_home -V
```

### Android
```bash
# ADB version
adb version

# List devices
adb devices

# Start emulator
emulator -avd Pixel_5_API_33

# List AVDs
emulator -list-avds
```

### iOS
```bash
# Xcode version
xcodebuild -version

# List simulators
xcrun simctl list devices

# Boot simulator
xcrun simctl boot "iPhone 15 Pro"

# Check connected real devices
idevice_id -l
```

### Appium
```bash
# Start Appium
appium

# Start on specific port
appium -p 4724

# Check Appium version
appium --version

# List drivers
appium driver list

# Update driver
appium driver update uiautomator2
```

### Framework
```bash
# Clone repository
git clone <your-repo-url>
cd testing-appium

# Compile
mvn clean compile

# Run Android tests
mvn clean test -Dtest=AndroidRunner

# Run iOS tests
mvn clean test -Dtest=iOSRunner

# Run with specific tag
mvn clean test -Dcucumber.filter.tags="@smoke"
```

---

## macOS-Specific Path Examples

### Project Paths
```bash
# macOS uses forward slashes
/Users/yourusername/Documents/testing-appium

# NOT Windows-style:
# C:\Users\yourusername\Documents\testing-appium
```

### Configuration File Paths
```bash
# Absolute path on macOS
app=/Users/yourusername/Documents/testing-appium/apps/android/app.apk

# Relative path (works on all platforms)
app=apps/android/app.apk
```

### Common macOS Directories
```bash
# Home directory
~
# or
/Users/yourusername

# Android SDK
~/Library/Android/sdk

# Appium files
~/.appium

# Maven repository
~/.m2

# Shell configuration
~/.zshrc  (Zsh)
~/.bash_profile  (Bash)
```

---

## Testing the Setup

### Verification Script

Create a file `verify-setup.sh`:

```bash
#!/bin/bash

echo "=== macOS Appium Setup Verification ==="
echo ""

echo "1. Java:"
java -version
echo ""

echo "2. Node & npm:"
node --version
npm --version
echo ""

echo "3. Appium:"
appium --version
echo ""

echo "4. Appium Drivers:"
appium driver list
echo ""

echo "5. Maven:"
mvn --version
echo ""

echo "6. Android SDK:"
echo $ANDROID_HOME
adb version
echo ""

echo "7. Xcode:"
xcodebuild -version
echo ""

echo "8. iOS Simulators:"
xcrun simctl list devices available | head -20
echo ""

echo "=== Verification Complete ==="
```

**Run it:**
```bash
chmod +x verify-setup.sh
./verify-setup.sh
```

---

## Complete Setup Checklist for macOS

- [ ] Homebrew installed
- [ ] Java 11+ installed and in PATH
- [ ] Node.js and npm installed
- [ ] Appium installed globally
- [ ] Appium drivers installed (uiautomator2, xcuitest)
- [ ] Appium Inspector installed
- [ ] Android Studio installed
- [ ] Android SDK configured
- [ ] ANDROID_HOME set in ~/.zshrc
- [ ] AVD (Android Virtual Device) created
- [ ] Xcode installed (from App Store)
- [ ] Xcode Command Line Tools installed
- [ ] iOS Simulator working
- [ ] Carthage installed
- [ ] ios-deploy installed
- [ ] Maven installed
- [ ] Framework cloned and compiled
- [ ] Can start Appium server
- [ ] Can connect to device/simulator

---

## Summary

### What Works on macOS:

✅ **Android Testing** - Emulators and real devices
✅ **iOS Testing** - Simulators and real devices (macOS ONLY!)
✅ **Both platforms** - Test Android and iOS from same machine
✅ **Better terminal** - Unix-based, powerful shell
✅ **Homebrew** - Easy package management

### macOS Advantages:

1. **Only platform for iOS testing**
2. **Better for cross-platform testing**
3. **Unix-based** (similar to Linux)
4. **Great development tools** (Xcode, Terminal, etc.)
5. **Package manager** (Homebrew makes life easier)

### Key Differences to Remember:

```bash
# Shell configuration file
~/.zshrc  (NOT ~/.bashrc on modern macOS)

# Path separator
/Users/name/path  (NOT C:\Users\name\path)

# Environment variables
export VAR=value  (NOT set VAR=value)

# Package manager
brew install package  (NOT chocolatey/scoop)
```

---

## Next Steps

1. ✅ Complete setup checklist above
2. ✅ Run verification script
3. ✅ Follow QUICKSTART_GUIDE.md (it works on macOS!)
4. ✅ Try TESTING_PREINSTALLED_APPS.md (test Safari/Calculator)
5. ✅ Build your first test!

**All the other documentation (QUICKSTART_GUIDE, ROADMAP, etc.) works on macOS!**

The commands are Unix-based and compatible with macOS. Just remember to use `~/.zshrc` for environment variables!

---

## Additional Resources

- **Homebrew**: https://brew.sh/
- **Xcode**: https://developer.apple.com/xcode/
- **Android Studio**: https://developer.android.com/studio
- **Appium**: https://appium.io/
- **iOS Developer**: https://developer.apple.com/

---

**You're all set for macOS!** 🍎🚀

The main difference from Windows is the setup process - once setup is complete, the framework and tests work identically!
