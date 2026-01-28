# Archived Feature Files

## Why These Features Were Archived

These feature files were designed for **native mobile app testing** (Android/iOS apps with APK/IPA files), not for **browser testing** (web pages in Chrome/Safari).

Since the current framework configuration focuses on **browser-based testing** using SauceDemo website, these features have been archived to avoid confusion and test conflicts.

## Archived Files

### Home.feature
- **Purpose:** Tests for native app home screen functionality
- **Tags:** `@smoke`, `@home`, `@navigation`, `@search`, `@notifications`, `@ui`, `@logout`
- **Page Objects Required:** `HomePage_Android`, `HomePage_iOS` (native)
- **Reason for Archiving:** Uses native app page objects incompatible with browser testing

### Login.feature
- **Purpose:** Tests for native app login functionality
- **Tags:** `@smoke`, `@login`, `@negative`, `@ui`
- **Page Objects Required:** `LoginPage_Android`, `LoginPage_iOS` (native)
- **Reason for Archiving:** Uses native app page objects incompatible with browser testing

## Current Active Features

### SauceDemo.feature
- **Purpose:** Tests web application login using mobile browsers
- **Tags:** `@smoke`, `@saucedemo`, `@browser`
- **Page Objects:** `SauceDemoLoginPage` (web-based with context switching)
- **Status:** ✅ Active - works with both iOS Safari and Android Chrome

## How to Re-Enable These Features

If you want to test native mobile apps again:

1. **Add APK/IPA files** to the `apps/` directory
2. **Update configuration** in `local-android.properties` or `local-ios.properties`
3. **Move feature files back** from `archive/` to `features/`
4. **Update test runners** to include `@smoke` tag again
5. **Ensure native page objects** are properly configured

## Test Runners Configuration

### Before Cleanup
```java
// iOSSafariRunner.java - Ran BOTH native and browser tests
tags = "@smoke or @saucedemo or @browser"
// This caused conflicts when @smoke tests (native) ran in browser mode
```

### After Cleanup
```java
// iOSSafariRunner.java - Runs ONLY browser tests
tags = "@saucedemo or @browser"
// Now focuses only on web application testing
```

## Mixed Testing Strategy

If you need to test both native apps AND web browsers:

1. **Create separate runners:**
   - `iOSNativeRunner.java` → runs native app tests with `@smoke`, `@login`, `@home`
   - `iOSSafariRunner.java` → runs browser tests with `@saucedemo`, `@browser`

2. **Keep features separated:**
   - `features/native/` → Home.feature, Login.feature
   - `features/browser/` → SauceDemo.feature

3. **Use different configurations:**
   - `local-ios.properties` → native app testing (with APK/IPA)
   - `local-ios-safari.properties` → browser testing (no APK/IPA)

## Summary

| Feature File | Test Type | Page Objects | Status |
|--------------|-----------|--------------|--------|
| **SauceDemo.feature** | Web/Browser | `SauceDemoLoginPage` (web) | ✅ Active |
| **Home.feature** | Native App | `HomePage_iOS/Android` (native) | 📦 Archived |
| **Login.feature** | Native App | `LoginPage_iOS/Android` (native) | 📦 Archived |

---

**Last Updated:** December 28, 2025
**Reason:** Cleanup to focus on browser testing and avoid test conflicts
