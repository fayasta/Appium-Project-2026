# iOS Apps Directory

## Purpose
This directory should contain your iOS application files (.app or .ipa) for testing.

## Instructions

1. Place your iOS app file(s) in this directory
   - `.app` file: For simulator testing
   - `.ipa` file: For real device testing

2. Update the `app` property in `src/test/resources/config/local-ios.properties` or `src/test/resources/config/saucelabs-ios.properties` to point to your app file

### Example:
```properties
# For local simulator
app=apps/ios/your-app.app

# For local real device
app=apps/ios/your-app.ipa

# For SauceLabs execution
app=storage:filename=your-app.ipa
```

## Important Notes

- App files are git-ignored by default to avoid committing large binary files
- **.app files**: Used for simulator testing (unzipped format)
- **.ipa files**: Used for real device testing (archived format)
- For real device testing, ensure your app is properly signed with a development or enterprise certificate
- You can have multiple app files for different app versions or environments

## Real Device Requirements

For testing on real iOS devices locally, you need:
1. Valid provisioning profile
2. Valid signing certificate
3. WebDriverAgent properly signed
4. Update capabilities with:
   - `xcodeOrgId`
   - `xcodeSigningId`
   - `updatedWDABundleId`

## SauceLabs

For SauceLabs execution:
1. Upload your IPA to SauceLabs using their web interface or API
2. Use the storage identifier in your configuration: `app=storage:filename=your-app.ipa` or `app=storage:<file-id>`
