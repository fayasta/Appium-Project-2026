# Context Switching for Mobile Browser Testing

## The Problem You Encountered

When you tried using `@FindBy(xpath="//input[@id='user-name']")` for the SauceDemo website, it didn't work. **Neither did the direct `id` locator**.

### Why Both Failed

```
Issue: NoSuchElementException - Cannot locate element

Root Cause: Driver was in NATIVE_APP context
           ↓
           Cannot see HTML elements
           ↓
           ALL web locators fail (id, xpath, css, name)
```

**The locator strategy wasn't the problem - the context was!**

---

## Understanding Appium Contexts

### What is a Context?

When Appium opens a mobile browser (Safari/Chrome), it operates in **two contexts**:

| Context | What It Can See | Use For |
|---------|----------------|---------|
| `NATIVE_APP` | Native mobile UI elements (buttons, navigation bar) | Browser chrome, native alerts |
| `WEBVIEW_chrome` or `WEBVIEW_1` | HTML/CSS/JS elements (web page content) | **Your web page elements** |

### Default Behavior

```java
// When test starts
driver.get("https://www.saucedemo.com");

// Driver is in: NATIVE_APP ❌
// Can see: Safari/Chrome browser UI
// Cannot see: HTML elements on the page

// Try to find element
@FindBy(id = "user-name")  // ❌ FAILS - element not in this context
@FindBy(xpath = "//input[@id='user-name']")  // ❌ FAILS - same context issue
```

---

## The Solution

### Before Fix (Your Original Code)

```java
public void navigateToUrl(String url) {
    driver.get(url);
    waitForElementToBeVisible(usernameField);  // ❌ FAILS - Wrong context
}
```

**Result:**
```
org.openqa.selenium.NoSuchElementException: Cannot locate an element
```

### After Fix (Updated Code)

```java
public void navigateToUrl(String url) {
    driver.get(url);

    // ✅ CRITICAL: Switch to WEBVIEW context
    boolean switched = switchToWebContext();
    if (!switched) {
        throw new RuntimeException("Failed to switch to WEBVIEW context");
    }

    waitForElementToBeVisible(usernameField);  // ✅ NOW WORKS
}
```

**Result:**
```
✅ Successfully switched to web context: WEBVIEW_chrome
✅ Element found: user-name
✅ Test passes
```

---

## How Context Switching Works

### Code Flow

```java
// 1. Method added to BasePage.java
protected boolean switchToWebContext() {
    // Get all available contexts
    Set<String> contextHandles = driver.getContextHandles();
    // Example: [NATIVE_APP, WEBVIEW_chrome, WEBVIEW_1]

    // Loop through and find WEBVIEW
    for (String context : contextHandles) {
        if (context.contains("WEBVIEW") || context.contains("CHROMIUM")) {
            driver.context(context);  // Switch to it
            return true;
        }
    }
    return false;
}
```

### What Happens Internally

```
Step 1: driver.getContextHandles()
        └─ Returns: [NATIVE_APP, WEBVIEW_chrome]

Step 2: Loop through contexts
        └─ Find: WEBVIEW_chrome ✓

Step 3: driver.context("WEBVIEW_chrome")
        └─ Driver now sees HTML DOM ✓

Step 4: Find element
        └─ @FindBy(id = "user-name") ✓ WORKS!
        └─ @FindBy(xpath = "//input[@id='user-name']") ✓ WORKS TOO!
```

---

## Now Both Locators Work!

### Option 1: Using Direct ID (Recommended)

```java
@FindBy(id = "user-name")
private WebElement usernameField;
```

**Pros:**
- ✅ Fastest (2-5x faster than xpath)
- ✅ Simplest syntax
- ✅ Most maintainable

### Option 2: Using XPath

```java
@FindBy(xpath = "//input[@id='user-name']")
private WebElement usernameField;
```

**Pros:**
- ✅ Works now (context switched)
- ✅ Flexible for complex queries

**Cons:**
- ⚠️ Slower than direct ID
- ⚠️ More complex
- ⚠️ Harder to maintain

---

## When You Inspect the Element

When you right-click → Inspect Element in browser, you see:

```html
<input type="text"
       id="user-name"
       name="user-name"
       placeholder="Username">
```

### Why Your XPath Should Work Now

```java
// All of these will NOW WORK (after context switch):

// 1. Direct ID (BEST)
@FindBy(id = "user-name")

// 2. XPath with ID
@FindBy(xpath = "//input[@id='user-name']")

// 3. XPath with name
@FindBy(xpath = "//input[@name='user-name']")

// 4. XPath with placeholder
@FindBy(xpath = "//input[@placeholder='Username']")

// 5. XPath with type and ID
@FindBy(xpath = "//input[@type='text' and @id='user-name']")

// 6. Name attribute
@FindBy(name = "user-name")

// 7. CSS selector
@FindBy(css = "input#user-name")
@FindBy(css = "input[name='user-name']")
```

**They all work because we're now in WEBVIEW context!**

---

## Testing the Fix

### Run Your Test Again

Run all iOS Safari tests:
```bash
mvn clean test -Dplatform=LOCAL_IOS_SAFARI
```

Run only the SauceDemo test:
```bash
mvn clean test -Dplatform=LOCAL_IOS_SAFARI -Dcucumber.filter.tags="@saucedemo"
```

Run only browser tests:
```bash
mvn clean test -Dplatform=LOCAL_IOS_SAFARI -Dcucumber.filter.tags="@browser"
```

### Expected Log Output

```
✅ Navigating to SauceDemo website: https://www.saucedemo.com
✅ Available contexts: [NATIVE_APP, WEBVIEW_chrome]
✅ Switched to web context: WEBVIEW_chrome
✅ Element 'Username Field' displayed status: true
✅ Entered text 'standard_user' in element: Username Field
✅ Test passes!
```

---

## Comparison: Before vs After

### Before (Failed)

```
driver.get("https://www.saucedemo.com")
         ↓
    Context: NATIVE_APP
         ↓
    Try to find: @FindBy(id = "user-name")
         ↓
    ❌ NoSuchElementException
```

### After (Success)

```
driver.get("https://www.saucedemo.com")
         ↓
    switchToWebContext()
         ↓
    Context: WEBVIEW_chrome
         ↓
    Try to find: @FindBy(id = "user-name")
         ↓
    ✅ Element found!
```

---

## Key Takeaways

1. **Locator wasn't the problem** - Both `id` and `xpath` are valid
2. **Context was the problem** - Driver couldn't see HTML elements
3. **Always switch context** - Call `switchToWebContext()` when testing web pages
4. **Use direct ID when possible** - Faster and simpler than XPath
5. **XPath works too** - But only use for complex scenarios

---

## Common Scenarios

### Scenario 1: Testing Website in Mobile Browser

```java
// ✅ CORRECT
public void navigateToUrl(String url) {
    driver.get(url);
    switchToWebContext();  // REQUIRED!
    waitForElementToBeVisible(usernameField);
}
```

### Scenario 2: Testing Native Mobile App

```java
// ✅ CORRECT - No context switch needed
public LoginPage_Android(AppiumDriver driver) {
    super(driver);
    // Native apps already in correct context
}
```

### Scenario 3: Hybrid App (Native + WebView)

```java
// Navigate native screens
switchToNativeContext();
clickNativeButton();

// Interact with embedded webview
switchToWebContext();
fillWebForm();

// Back to native
switchToNativeContext();
clickBackButton();
```

---

## Debugging Context Issues

### Check Available Contexts

```java
Set<String> contexts = driver.getContextHandles();
System.out.println("Available contexts: " + contexts);
// Output: [NATIVE_APP, WEBVIEW_chrome]

String current = driver.getContext();
System.out.println("Current context: " + current);
// Output: NATIVE_APP (before switch)
// Output: WEBVIEW_chrome (after switch)
```

### Common Error Messages

| Error | Cause | Solution |
|-------|-------|----------|
| `NoSuchElementException` | Wrong context | Call `switchToWebContext()` |
| `No WEBVIEW context found` | Page not loaded or no webview | Wait for page load, check URL |
| `Cannot switch to context` | Browser not ready | Add wait before switching |

---

## Summary

Your `@FindBy(xpath="//input[@id='user-name']")` will **NOW WORK** because we added context switching!

But remember:
- ✅ Use `@FindBy(id = "user-name")` - **Faster**
- ⚠️ Use `@FindBy(xpath = "//input[@id='user-name']")` - **Works, but slower**

**The locator strategy doesn't matter if you're in the wrong context!**

---

**Document Version:** 1.0
**Last Updated:** December 28, 2025
**Related Files:**
- `BasePage.java` - Context switching methods added
- `SauceDemoLoginPage.java` - Calls `switchToWebContext()` on navigate
