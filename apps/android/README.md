# Android Apps Directory

## Purpose
This directory should contain your Android application files (.apk) for testing.

## Instructions

1. Place your Android APK file(s) in this directory
2. Update the `app` property in `src/test/resources/config/local-android.properties` or `src/test/resources/config/saucelabs-android.properties` to point to your APK file

### Example:
```properties
# For local execution
app=apps/android/your-app.apk

# For SauceLabs execution
app=storage:filename=your-app.apk
```

## Important Notes

- APK files are git-ignored by default to avoid committing large binary files
- Make sure your APK is built for the correct architecture (arm64-v8a, armeabi-v7a, x86, x86_64)
- For testing on emulators, ensure your APK is compatible with the emulator's architecture
- You can have multiple APK files for different app versions or build types (debug, release, staging, etc.)

## SauceLabs

For SauceLabs execution:
1. Upload your APK to SauceLabs using their web interface or API
2. Use the storage identifier in your configuration: `app=storage:filename=your-app.apk` or `app=storage:<file-id>`
