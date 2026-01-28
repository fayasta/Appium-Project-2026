# Handling Safari "Save Password" Prompt

## The Problem

When testing login flows in Safari on iOS, a native system dialog appears after successful login:

```
┌──────────────────────────────────┐
│  Save Password for Website?     │
│                                  │
│  Username: standard_user         │
│  Password: ••••••••••••          │
│                                  │
│  [    Save Password    ]         │
│  [      Not Now        ]         │
└──────────────────────────────────┘
```

This dialog:
- ✅ Is a **native iOS element** (not HTML)
- ✅ Blocks test execution until dismissed
- ✅ Appears in `NATIVE_APP` context
- ✅ Cannot be found using web locators (`@FindBy`)

---

## The Solution

### Automatic Dismissal (Implemented ✅)

The framework automatically handles this prompt after login:

```java
public void login(String username, String password) {
    enterUsername(username);
    enterPassword(password);
    clickLoginButton();

    // Automatically dismisses password prompt
    dismissSafariSavePasswordPrompt();  // ✅ Added automatically
}
```

### How It Works

```
Step 1: User clicks login button (in WEBVIEW context)
        ↓
Step 2: Safari shows "Save Password" dialog (native iOS)
        ↓
Step 3: dismissSafariSavePasswordPrompt() method:
        ├─ Save current context (WEBVIEW)
        ├─ Switch to NATIVE_APP context
        ├─ Find "Not Now" button by name
        ├─ Click "Not Now"
        ├─ Switch back to WEBVIEW context
        └─ Continue test ✅
```

---

## Implementation Details

### Method in BasePage.java

```java
protected boolean dismissSafariSavePasswordPrompt() {
    // 1. Save current context
    String originalContext = ((SupportsContextSwitching) driver).getContext();

    // 2. Switch to native context
    switchToNativeContext();

    // 3. Find and click "Not Now" button
    WebElement notNowButton = driver.findElement(By.name("Not Now"));
    notNowButton.click();

    // 4. Switch back to webview
    if (originalContext.contains("WEBVIEW")) {
        switchToWebContext();
    }

    return true;
}
```

### Locator Strategy

```java
// ✅ CORRECT: Using By.name() for native iOS element
driver.findElement(By.name("Not Now"))

// ❌ WRONG: Cannot use web locators
@FindBy(id = "not-now")  // Won't work - not an HTML element
@FindBy(xpath = "//button[text()='Not Now']")  // Won't work - not in DOM
```

---

## Alternative Approaches

### Option 1: Disable Password Autofill (Prevent Dialog)

Add Safari capability to prevent the prompt from appearing:

```properties
# In local-ios-safari.properties
safariAllowPopups=false
safariIgnoreFraudWarning=true
```

**Pros:**
- ✅ Prompt doesn't appear
- ✅ Faster test execution

**Cons:**
- ⚠️ Doesn't test real user experience
- ⚠️ May not work on all iOS versions

### Option 2: Manual Dismissal in Test Steps

Call the method manually when needed:

```java
@When("I login with valid credentials")
public void iLoginWithValidCredentials() {
    loginPage.enterUsername("standard_user");
    loginPage.enterPassword("secret_sauce");
    loginPage.clickLoginButton();

    // Manually dismiss prompt
    loginPage.dismissSafariSavePasswordPrompt();

    // Continue with test
}
```

**Pros:**
- ✅ Full control over when to dismiss
- ✅ Can add assertions before dismissing

**Cons:**
- ⚠️ More code in test steps
- ⚠️ Easy to forget

### Option 3: Use Appium Settings (iOS 14+)

Disable password autofill via Appium settings:

```java
// In capabilities
Map<String, Object> safariOptions = new HashMap<>();
safariOptions.put("safariAllowPopups", false);
capabilities.setCapability("safari:options", safariOptions);
```

**Pros:**
- ✅ No code changes needed in tests
- ✅ Works system-wide

**Cons:**
- ⚠️ iOS version dependent
- ⚠️ May require additional setup

---

## Different Button Labels

The button text may vary by iOS version and language:

| iOS Version | Button Text | Locator |
|-------------|-------------|---------|
| iOS 13-15 | "Not Now" | `By.name("Not Now")` |
| iOS 16+ | "Not Now" | `By.name("Not Now")` |
| iOS 12 | "Never for This Website" | `By.name("Never for This Website")` |

### Robust Implementation

Handle multiple possible button texts:

```java
protected boolean dismissSafariSavePasswordPrompt() {
    switchToNativeContext();

    String[] buttonTexts = {
        "Not Now",
        "Never for This Website",
        "Never",
        "No Thanks"
    };

    for (String buttonText : buttonTexts) {
        try {
            WebElement button = driver.findElement(By.name(buttonText));
            button.click();
            LoggerUtil.info("Clicked '" + buttonText + "' on password prompt");
            switchToWebContext();
            return true;
        } catch (NoSuchElementException e) {
            // Try next button text
        }
    }

    // Prompt not found - may not have appeared
    switchToWebContext();
    return false;
}
```

---

## Chrome/Android Equivalent

Chrome on Android has similar prompts:

### Chrome "Save Password" Dialog

```java
protected boolean dismissChromeSavePasswordPrompt() {
    try {
        // Chrome shows a native Android dialog
        WebElement neverButton = driver.findElement(
            By.id("com.android.chrome:id/negative_button")
        );
        neverButton.click();
        return true;
    } catch (NoSuchElementException e) {
        return false;
    }
}
```

---

## Debugging Tips

### Check Current Context

```java
// See what context you're in
String context = ((SupportsContextSwitching) driver).getContext();
System.out.println("Current context: " + context);
// Output: NATIVE_APP or WEBVIEW_chrome
```

### List All Contexts

```java
Set<String> contexts = ((SupportsContextSwitching) driver).getContextHandles();
System.out.println("Available contexts: " + contexts);
// Output: [NATIVE_APP, WEBVIEW_chrome]
```

### Take Screenshot

```java
// Take screenshot to see what's on screen
File screenshot = driver.getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(screenshot, new File("debug.png"));
```

### Get Page Source

```java
// In NATIVE_APP context - shows iOS elements
switchToNativeContext();
String pageSource = driver.getPageSource();
System.out.println(pageSource);
// Will show: <XCUIElementTypeButton name="Not Now">

// In WEBVIEW context - shows HTML
switchToWebContext();
String html = driver.getPageSource();
System.out.println(html);
// Will show: <input id="user-name">
```

---

## Common Issues

### Issue 1: Button Not Found

```
NoSuchElementException: Cannot find element "Not Now"
```

**Cause:** Wrong context or button text changed

**Solution:**
```java
// Check context first
switchToNativeContext();

// Try multiple button texts
try {
    driver.findElement(By.name("Not Now")).click();
} catch (NoSuchElementException e) {
    driver.findElement(By.name("Never for This Website")).click();
}
```

### Issue 2: Element Not Interactable

```
ElementNotInteractableException: Element is not visible
```

**Cause:** Dialog hasn't appeared yet

**Solution:**
```java
// Wait for dialog to appear
Thread.sleep(1000);

// Or use explicit wait
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
wait.until(ExpectedConditions.presenceOfElementLocated(By.name("Not Now")));
```

### Issue 3: Wrong Context After Dismissal

```
NoSuchElementException: Cannot find element "user-name"
```

**Cause:** Forgot to switch back to WEBVIEW

**Solution:**
```java
protected boolean dismissSafariSavePasswordPrompt() {
    String originalContext = getCurrentContext();

    switchToNativeContext();
    // ... dismiss prompt ...

    // IMPORTANT: Switch back!
    if (originalContext.contains("WEBVIEW")) {
        switchToWebContext();
    }

    return true;
}
```

---

## Best Practices

### ✅ Do's

1. **Always save and restore context**
   ```java
   String originalContext = getCurrentContext();
   switchToNativeContext();
   // ... do work ...
   restoreContext(originalContext);
   ```

2. **Handle gracefully if prompt doesn't appear**
   ```java
   try {
       dismissSafariSavePasswordPrompt();
   } catch (NoSuchElementException e) {
       // Prompt didn't appear - that's OK
       LoggerUtil.debug("Password prompt not shown");
   }
   ```

3. **Add waits for dialog to appear**
   ```java
   Thread.sleep(1000);  // Wait for prompt
   ```

4. **Log what's happening**
   ```java
   LoggerUtil.info("Dismissing Safari password prompt");
   ```

### ❌ Don'ts

1. **Don't use web locators for native dialogs**
   ```java
   // WRONG - won't work
   @FindBy(id = "not-now")
   ```

2. **Don't forget to switch back to WEBVIEW**
   ```java
   // WRONG - leaves you in native context
   switchToNativeContext();
   clickNotNow();
   // Forgot to switch back!
   ```

3. **Don't fail test if prompt doesn't appear**
   ```java
   // WRONG - too strict
   if (!dismissPrompt()) {
       throw new Exception("Prompt not found!");
   }
   ```

---

## Testing the Implementation

### Manual Test

```java
@Test
public void testPasswordPromptDismissal() {
    // Navigate and login
    loginPage.navigateToUrl("https://saucedemo.com");
    loginPage.enterUsername("standard_user");
    loginPage.enterPassword("secret_sauce");
    loginPage.clickLoginButton();

    // Password prompt should appear
    Thread.sleep(2000);

    // Check current context
    Set<String> contexts = driver.getContextHandles();
    System.out.println("Contexts: " + contexts);

    // Switch to native and look for button
    switchToNativeContext();
    WebElement notNow = driver.findElement(By.name("Not Now"));
    System.out.println("Found button: " + notNow.getText());

    // Dismiss prompt
    dismissSafariSavePasswordPrompt();

    // Verify we're back in webview
    String context = getCurrentContext();
    System.out.println("Current context: " + context);
    assert context.contains("WEBVIEW");
}
```

---

## Summary

| Aspect | Details |
|--------|---------|
| **Dialog Type** | Native iOS system dialog |
| **Context** | NATIVE_APP (not WEBVIEW) |
| **Locator** | `By.name("Not Now")` |
| **Button Variants** | "Not Now", "Never for This Website" |
| **Implementation** | `dismissSafariSavePasswordPrompt()` in BasePage |
| **When Called** | Automatically after `login()` method |
| **Fallback** | Gracefully continues if prompt doesn't appear |

---

**Your tests will now automatically handle the Safari password prompt! 🎉**

**Document Version:** 1.0
**Last Updated:** December 28, 2025
