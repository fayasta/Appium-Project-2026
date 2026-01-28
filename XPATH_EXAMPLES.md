# XPath Examples and Syntax Guide

## Table of Contents
- [Basic XPath Syntax](#basic-xpath-syntax)
- [When to Use XPath](#when-to-use-xpath)
- [Common XPath Patterns](#common-xpath-patterns)
- [XPath Axes](#xpath-axes)
- [Advanced XPath](#advanced-xpath)
- [Performance Tips](#performance-tips)

---

## Basic XPath Syntax

### Element with Specific Attribute

```java
// Find input with id='user-name'
@FindBy(xpath = "//input[@id='user-name']")

// ✅ BETTER: Use direct ID
@FindBy(id = "user-name")
```

### Syntax Breakdown

```
//input[@id='user-name']
│ │     └─ Attribute condition
│ └─ Element tag
└─ Search anywhere in document

Explanation:
//      = Search anywhere in document (not just direct children)
input   = Element tag name
[@id='user-name'] = Attribute condition
```

---

## When to Use XPath

### ❌ Don't Use XPath For:

```java
// DON'T: When ID is available
@FindBy(xpath = "//input[@id='username']")
// DO: Use direct ID
@FindBy(id = "username")

// DON'T: When name is available
@FindBy(xpath = "//input[@name='email']")
// DO: Use name
@FindBy(name = "email")

// DON'T: When CSS selector is simpler
@FindBy(xpath = "//input[@class='form-control']")
// DO: Use CSS
@FindBy(css = "input.form-control")
```

### ✅ Do Use XPath For:

1. **Finding by text content**
2. **Parent-child relationships**
3. **Sibling navigation**
4. **Complex conditions**
5. **Dynamic element selection**

---

## Common XPath Patterns

### 1. Find by Text Content

```java
// Exact text match
@FindBy(xpath = "//button[text()='Login']")
@FindBy(xpath = "//button[text()='Add to cart']")
@FindBy(xpath = "//a[text()='Forgot Password?']")

// Text contains
@FindBy(xpath = "//div[contains(text(), 'Welcome')]")
@FindBy(xpath = "//span[contains(text(), 'Error')]")
@FindBy(xpath = "//p[contains(text(), 'Successfully')]")

// Text starts with
@FindBy(xpath = "//h1[starts-with(text(), 'Welcome')]")
@FindBy(xpath = "//div[starts-with(text(), 'Error:')]")
```

### 2. Find by Attribute Value

```java
// Exact attribute match
@FindBy(xpath = "//input[@type='text']")
@FindBy(xpath = "//button[@type='submit']")
@FindBy(xpath = "//input[@placeholder='Username']")

// Attribute contains value
@FindBy(xpath = "//div[contains(@class, 'error')]")
@FindBy(xpath = "//button[contains(@class, 'btn-primary')]")
@FindBy(xpath = "//input[contains(@id, 'username')]")

// Attribute starts with value
@FindBy(xpath = "//button[starts-with(@id, 'add-to-cart-')]")
@FindBy(xpath = "//div[starts-with(@class, 'product-')]")

// Attribute ends with value (XPath 2.0, may not work in all browsers)
@FindBy(xpath = "//button[ends-with(@id, '-button')]")
```

### 3. Multiple Attributes (AND condition)

```java
// Both conditions must be true
@FindBy(xpath = "//input[@type='text' and @name='username']")
@FindBy(xpath = "//button[@type='submit' and @class='btn-primary']")
@FindBy(xpath = "//div[@class='product' and @data-available='true']")

// Three conditions
@FindBy(xpath = "//input[@type='text' and @name='username' and @required]")
```

### 4. Multiple Attributes (OR condition)

```java
// Either condition can be true
@FindBy(xpath = "//button[@id='submit' or @name='submit']")
@FindBy(xpath = "//input[@type='text' or @type='email']")
```

### 5. Negation (NOT condition)

```java
// Element that does NOT have specific attribute
@FindBy(xpath = "//input[@type='text' and not(@disabled)]")
@FindBy(xpath = "//button[not(contains(@class, 'disabled'))]")
@FindBy(xpath = "//div[not(@hidden)]")
```

---

## XPath Axes (Navigation)

### Parent-Child Relationships

```java
// Direct child (/)
@FindBy(xpath = "//div[@class='container']/input")

// Any descendant (//)
@FindBy(xpath = "//div[@class='container']//input")

// Parent
@FindBy(xpath = "//input[@id='username']/parent::div")

// Ancestor (any parent, grandparent, etc.)
@FindBy(xpath = "//input[@id='username']/ancestor::form")
@FindBy(xpath = "//button/ancestor::div[@class='modal']")
```

### Sibling Navigation

```java
// Following sibling (next sibling at same level)
@FindBy(xpath = "//label[text()='Username']/following-sibling::input")
@FindBy(xpath = "//div[@class='product-name']/following-sibling::div[@class='price']")

// Preceding sibling (previous sibling at same level)
@FindBy(xpath = "//div[@class='price']/preceding-sibling::div[@class='product-name']")

// Following (any element after, not just siblings)
@FindBy(xpath = "//h1[@class='title']/following::button[1]")

// Preceding (any element before, not just siblings)
@FindBy(xpath = "//button[@id='submit']/preceding::input[1]")
```

### Real-World Example: SauceDemo

```java
// Find "Add to cart" button for specific product by navigating from product name
@FindBy(xpath = "//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button")

// Find price that comes after product name
@FindBy(xpath = "//div[@class='inventory_item_name']/following-sibling::div[@class='inventory_item_price']")

// Find product container from button inside it
@FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-backpack']/ancestor::div[@class='inventory_item']")
```

---

## Advanced XPath

### Index-Based Selection

```java
// First element
@FindBy(xpath = "(//div[@class='product'])[1]")
@FindBy(xpath = "//div[@class='product-list']/div[1]")

// Last element
@FindBy(xpath = "(//div[@class='product'])[last()]")

// Second element
@FindBy(xpath = "(//div[@class='product'])[2]")

// Third element
@FindBy(xpath = "(//div[@class='product'])[3]")

// Position less than 4 (first three)
@FindBy(xpath = "//div[@class='product'][position() < 4]")

// Position greater than 2 (skip first two)
@FindBy(xpath = "//div[@class='product'][position() > 2]")
```

### Combining Multiple Conditions

```java
// AND + OR
@FindBy(xpath = "//button[@type='submit' and (@class='primary' or @class='btn-primary')]")

// Contains with AND
@FindBy(xpath = "//div[contains(@class, 'product') and contains(@class, 'active')]")

// Multiple contains
@FindBy(xpath = "//div[contains(@class, 'product') and contains(text(), 'Backpack')]")

// NOT with OR
@FindBy(xpath = "//button[not(@disabled) and (@type='submit' or @type='button')]")
```

### Dynamic XPath with Parameters

```java
/**
 * Build XPath dynamically for different products
 */
public void addProductToCart(String productName) {
    String xpath = String.format(
        "//div[text()='%s']/ancestor::div[@class='inventory_item']//button[contains(text(), 'Add to cart')]",
        productName
    );
    driver.findElement(By.xpath(xpath)).click();
}

/**
 * Get price of specific product
 */
public String getProductPrice(String productName) {
    String xpath = String.format(
        "//div[text()='%s']/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']",
        productName
    );
    return driver.findElement(By.xpath(xpath)).getText();
}

/**
 * Select item from dropdown by visible text
 */
public void selectDropdownOption(String optionText) {
    String xpath = String.format(
        "//select[@class='product_sort_container']/option[text()='%s']",
        optionText
    );
    driver.findElement(By.xpath(xpath)).click();
}
```

---

## Performance Tips

### Performance Comparison

```java
// ❌ SLOW: Absolute XPath (NEVER USE)
@FindBy(xpath = "/html/body/div[1]/div/div/div/form/div[1]/input")
// Breaks with any HTML structure change

// ⚠️ SLOWER: XPath with ID
@FindBy(xpath = "//input[@id='user-name']")
// Speed: ~20-50ms

// ✅ FASTER: Direct ID
@FindBy(id = "user-name")
// Speed: ~5-10ms (2-5x faster!)
```

### Optimization Strategies

```java
// ❌ BAD: Too generic, matches many elements
@FindBy(xpath = "//div//div//input")

// ✅ GOOD: Specific and targeted
@FindBy(xpath = "//div[@class='login-form']//input[@type='text']")

// ❌ BAD: Absolute path (brittle and slow)
@FindBy(xpath = "/html/body/div[1]/div[2]/div[3]/input")

// ✅ GOOD: Relative path with specific attributes
@FindBy(xpath = "//div[@id='login']//input[@name='username']")

// ❌ BAD: Multiple wildcards
@FindBy(xpath = "//*[@class='form']//*[@type='text']")

// ✅ GOOD: Specific element types
@FindBy(xpath = "//form[@class='login-form']//input[@type='text']")
```

---

## Real-World Examples by Scenario

### Scenario 1: Form with No IDs

```html
<form class="login-form">
  <label>Username</label>
  <input type="text" placeholder="Enter username">
  <label>Password</label>
  <input type="password" placeholder="Enter password">
  <button type="submit">Login</button>
</form>
```

```java
// Find input by placeholder
@FindBy(xpath = "//input[@placeholder='Enter username']")
private WebElement usernameField;

// Find input by type and position
@FindBy(xpath = "//form[@class='login-form']//input[@type='text']")
private WebElement usernameFieldByType;

// Find button by text
@FindBy(xpath = "//button[text()='Login']")
private WebElement loginButton;

// Find input after specific label
@FindBy(xpath = "//label[text()='Username']/following-sibling::input")
private WebElement usernameAfterLabel;
```

### Scenario 2: Product List

```html
<div class="inventory_item">
  <div class="inventory_item_name">Sauce Labs Backpack</div>
  <div class="inventory_item_price">$29.99</div>
  <button id="add-to-cart-sauce-labs-backpack">Add to cart</button>
</div>
```

```java
// Find specific product by name
@FindBy(xpath = "//div[@class='inventory_item_name' and text()='Sauce Labs Backpack']")
private WebElement backpackProduct;

// Find price of specific product
@FindBy(xpath = "//div[text()='Sauce Labs Backpack']/following-sibling::div[@class='inventory_item_price']")
private WebElement backpackPrice;

// Find button for specific product
@FindBy(xpath = "//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button")
private WebElement backpackAddToCartButton;

// Find all products
@FindBy(xpath = "//div[@class='inventory_item']")
private List<WebElement> allProducts;

// Find first 3 products
@FindBy(xpath = "//div[@class='inventory_item'][position() <= 3]")
private List<WebElement> firstThreeProducts;
```

### Scenario 3: Dynamic Content

```html
<!-- IDs generated dynamically -->
<div id="notification-12345" class="notification success">
  <span>Operation successful</span>
  <button class="close-btn">×</button>
</div>
```

```java
// Find by partial ID
@FindBy(xpath = "//div[starts-with(@id, 'notification-')]")
private WebElement notification;

// Find by class and text
@FindBy(xpath = "//div[contains(@class, 'notification')]//span[contains(text(), 'successful')]")
private WebElement successNotification;

// Find close button in notification
@FindBy(xpath = "//div[starts-with(@id, 'notification-')]//button[@class='close-btn']")
private WebElement closeNotificationButton;
```

### Scenario 4: Tables

```html
<table id="products-table">
  <tr>
    <td>Product A</td>
    <td>$10</td>
    <td><button>Buy</button></td>
  </tr>
  <tr>
    <td>Product B</td>
    <td>$20</td>
    <td><button>Buy</button></td>
  </tr>
</table>
```

```java
// Find specific row by product name
@FindBy(xpath = "//table[@id='products-table']//tr[td[text()='Product A']]")
private WebElement productARow;

// Find price of specific product
@FindBy(xpath = "//table[@id='products-table']//tr[td[text()='Product A']]/td[2]")
private WebElement productAPrice;

// Find buy button for specific product
@FindBy(xpath = "//table[@id='products-table']//tr[td[text()='Product A']]//button")
private WebElement productABuyButton;

// Find all prices (second column)
@FindBy(xpath = "//table[@id='products-table']//tr/td[2]")
private List<WebElement> allPrices;
```

---

## Summary: XPath Decision Tree

```
Do you need to find an element?
│
├─ Does it have an ID?
│  └─ YES → Use @FindBy(id = "...") ✅ STOP HERE
│
├─ Does it have a unique name?
│  └─ YES → Use @FindBy(name = "...") ✅ STOP HERE
│
├─ Can you use CSS selector?
│  └─ YES → Use @FindBy(css = "...") ✅ CONSIDER THIS
│
└─ Need complex navigation?
   └─ YES → Use XPath ⚠️ LAST RESORT
      │
      ├─ Find by text? → //button[text()='Login']
      ├─ Find by parent-child? → //div[@class='form']//input
      ├─ Find by sibling? → //label/following-sibling::input
      ├─ Find by attribute? → //input[contains(@class, 'username')]
      └─ Find by position? → (//div[@class='item'])[1]
```

---

## Quick Reference Card

| Task | XPath Example |
|------|---------------|
| Find by ID | `//input[@id='username']` |
| Find by text | `//button[text()='Login']` |
| Find by contains text | `//div[contains(text(), 'Error')]` |
| Find by class | `//div[@class='error-message']` |
| Find by partial class | `//div[contains(@class, 'error')]` |
| Find by attribute | `//input[@type='text']` |
| Find child | `//div[@class='form']/input` |
| Find descendant | `//div[@class='form']//input` |
| Find parent | `//input/parent::div` |
| Find ancestor | `//input/ancestor::form` |
| Find next sibling | `//label/following-sibling::input` |
| Find previous sibling | `//input/preceding-sibling::label` |
| Find first element | `(//div[@class='item'])[1]` |
| Find last element | `(//div[@class='item'])[last()]` |
| Multiple conditions (AND) | `//input[@type='text' and @name='user']` |
| Multiple conditions (OR) | `//input[@type='text' or @type='email']` |
| NOT condition | `//button[not(@disabled)]` |

---

**Remember:** XPath should be your **last choice**, not your first!

**Document Version:** 1.0
**Last Updated:** December 28, 2025
