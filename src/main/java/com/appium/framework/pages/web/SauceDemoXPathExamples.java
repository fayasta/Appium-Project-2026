package com.appium.framework.pages.web;

import com.appium.framework.pages.BasePage;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * XPath Examples for SauceDemo Website
 *
 * This class demonstrates various XPath strategies and when to use them.
 * Note: Direct locators (id, name, css) are always preferred over XPath when available.
 */
public class SauceDemoXPathExamples extends BasePage {

    // ===========================================
    // SECTION 1: BAD XPATH - Don't use when ID/name available
    // ===========================================

    /**
     * ❌ BAD: Using XPath when ID is available
     * Performance: Slow (XPath parsing overhead)
     * Maintainability: Poor (unnecessary complexity)
     */
    @FindBy(xpath = "//input[@id='user-name']")
    private WebElement usernameXPath;

    /**
     * ✅ BETTER: Use direct ID selector
     * Performance: Fast (direct DOM lookup)
     * Maintainability: Good (simple and clear)
     */
    @FindBy(id = "user-name")
    private WebElement usernameDirect;

    // ===========================================
    // SECTION 2: ACCEPTABLE XPATH - When no better option exists
    // ===========================================

    /**
     * ✅ ACCEPTABLE: Finding element by visible text
     * Use when: Element has no ID/name but has unique text
     */
    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement errorMessageByAttribute;

    /**
     * ✅ ACCEPTABLE: Finding element by text content
     * Use when: Element has no ID but has unique text
     */
    @FindBy(xpath = "//button[text()='Add to cart']")
    private WebElement addToCartButtonByText;

    /**
     * ✅ ACCEPTABLE: Finding element with contains
     * Use when: Attribute value is dynamic or partial match needed
     */
    @FindBy(xpath = "//div[contains(@class, 'inventory_item_description')]")
    private WebElement productDescription;

    // ===========================================
    // SECTION 3: USEFUL XPATH - Complex scenarios
    // ===========================================

    /**
     * ✅ USEFUL: Parent-child relationship
     * Use when: Need to find element within specific container
     */
    @FindBy(xpath = "//div[@class='login-box']//input[@type='password']")
    private WebElement passwordInLoginBox;

    /**
     * ✅ USEFUL: Finding sibling elements
     * Use when: Need to find element related to another element
     *
     * Example: Find the price that comes after a product name
     */
    @FindBy(xpath = "//div[@class='inventory_item_name']/following-sibling::div[@class='inventory_item_price']")
    private WebElement priceAfterProductName;

    /**
     * ✅ USEFUL: Finding by multiple attributes
     * Use when: Need to narrow down to specific element
     */
    @FindBy(xpath = "//button[@class='btn btn_primary btn_small btn_inventory' and contains(text(), 'Add to cart')]")
    private WebElement addToCartSpecific;

    /**
     * ✅ USEFUL: Finding nth element
     * Use when: Need to select specific item from list
     */
    @FindBy(xpath = "(//div[@class='inventory_item'])[1]")
    private WebElement firstInventoryItem;

    @FindBy(xpath = "(//div[@class='inventory_item'])[last()]")
    private WebElement lastInventoryItem;

    /**
     * ✅ USEFUL: Finding element with partial class name
     * Use when: Class names have dynamic portions
     */
    @FindBy(xpath = "//button[contains(@class, 'btn_inventory')]")
    private WebElement buttonWithInventoryClass;

    /**
     * ✅ USEFUL: Finding ancestor element
     * Use when: Need to find parent/container of known element
     */
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-backpack']/ancestor::div[@class='inventory_item']")
    private WebElement productContainerOfButton;

    /**
     * ✅ USEFUL: Combining multiple conditions with 'and'
     * Use when: Need very specific element selection
     */
    @FindBy(xpath = "//input[@type='text' and @placeholder='Username' and @data-test='username']")
    private WebElement usernameMultipleConditions;

    /**
     * ✅ USEFUL: Finding element by data attribute
     * Use when: Developers provide data-test or data-id attributes
     */
    @FindBy(xpath = "//button[@data-test='add-to-cart-sauce-labs-backpack']")
    private WebElement addToCartByDataAttribute;

    // ===========================================
    // SECTION 4: ADVANCED XPATH EXAMPLES
    // ===========================================

    /**
     * ADVANCED: Find all product names and get the one containing specific text
     * Use when: Need to find element with partial text match
     */
    @FindBy(xpath = "//div[@class='inventory_item_name' and contains(text(), 'Backpack')]")
    private WebElement backpackProduct;

    /**
     * ADVANCED: Find button based on sibling's text
     * Use when: Button has no unique identifier but related element does
     *
     * Example: Click "Add to cart" button for product with name "Sauce Labs Backpack"
     */
    @FindBy(xpath = "//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button")
    private WebElement addToCartForBackpack;

    /**
     * ADVANCED: Find element that does NOT have a specific attribute
     * Use when: Need to exclude certain elements
     */
    @FindBy(xpath = "//button[contains(@class, 'btn_inventory') and not(contains(text(), 'Remove'))]")
    private WebElement addToCartButtonsOnly;

    /**
     * ADVANCED: Count-based selection
     * Use when: Need to select based on position relative to other elements
     */
    @FindBy(xpath = "//div[@class='inventory_item'][position() < 4]")
    private WebElement firstThreeProducts;

    /**
     * ADVANCED: Using 'or' condition
     * Use when: Element can be identified by one of multiple attributes
     */
    @FindBy(xpath = "//button[@id='login-button' or @name='login-button']")
    private WebElement loginButtonEither;

    /**
     * ADVANCED: Starts-with for dynamic IDs
     * Use when: ID has static prefix but dynamic suffix
     */
    @FindBy(xpath = "//button[starts-with(@id, 'add-to-cart-')]")
    private WebElement anyAddToCartButton;

    /**
     * ADVANCED: Combining starts-with and contains
     * Use when: Need very specific dynamic element selection
     */
    @FindBy(xpath = "//div[starts-with(@class, 'inventory') and contains(@class, 'description')]")
    private WebElement inventoryDescription;

    // ===========================================
    // SECTION 5: XPATH AXES EXAMPLES
    // ===========================================

    /**
     * AXES: Following-sibling
     * Find the next sibling element
     */
    @FindBy(xpath = "//div[@class='inventory_item_name']/following-sibling::div[@class='inventory_item_price']")
    private WebElement priceSiblingOfName;

    /**
     * AXES: Preceding-sibling
     * Find the previous sibling element
     */
    @FindBy(xpath = "//div[@class='inventory_item_price']/preceding-sibling::div[@class='inventory_item_name']")
    private WebElement nameBeforePrice;

    /**
     * AXES: Ancestor
     * Find parent, grandparent, or any ancestor
     */
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-backpack']/ancestor::div[@class='inventory_item']")
    private WebElement productContainer;

    /**
     * AXES: Descendant
     * Find any descendant (child, grandchild, etc.)
     */
    @FindBy(xpath = "//div[@class='inventory_list']/descendant::button")
    private WebElement anyButtonInInventory;

    /**
     * AXES: Following
     * Find any following element (not just siblings)
     */
    @FindBy(xpath = "//div[@class='inventory_item_name']/following::button[1]")
    private WebElement firstButtonAfterName;

    /**
     * AXES: Preceding
     * Find any preceding element (not just siblings)
     */
    @FindBy(xpath = "//button[@class='btn_inventory']/preceding::div[@class='inventory_item_name'][1]")
    private WebElement productNameBeforeButton;

    /**
     * Constructor
     *
     * @param driver AppiumDriver instance
     */
    public SauceDemoXPathExamples(AppiumDriver driver) {
        super(driver);
    }

    // ===========================================
    // PERFORMANCE COMPARISON METHODS
    // ===========================================

    /**
     * Demonstration method showing performance difference
     */
    public void demonstratePerformanceDifference() {
        long startTime, endTime;

        // Using XPath (slower)
        startTime = System.currentTimeMillis();
        usernameXPath.isDisplayed();
        endTime = System.currentTimeMillis();
        System.out.println("XPath lookup time: " + (endTime - startTime) + "ms");

        // Using direct ID (faster)
        startTime = System.currentTimeMillis();
        usernameDirect.isDisplayed();
        endTime = System.currentTimeMillis();
        System.out.println("Direct ID lookup time: " + (endTime - startTime) + "ms");
    }

    // ===========================================
    // PRACTICAL USAGE EXAMPLES
    // ===========================================

    /**
     * Example: Add specific product to cart by name
     * This is a GOOD use of XPath because we need to find button related to specific product
     */
    public void addProductToCartByName(String productName) {
        String xpath = String.format(
            "//div[text()='%s']/ancestor::div[@class='inventory_item']//button[contains(text(), 'Add to cart')]",
            productName
        );
        // Would use driver.findElement(By.xpath(xpath)).click();
    }

    /**
     * Example: Get price of specific product by name
     * This is a GOOD use of XPath for related element navigation
     */
    public String getProductPrice(String productName) {
        String xpath = String.format(
            "//div[text()='%s']/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']",
            productName
        );
        // Would use driver.findElement(By.xpath(xpath)).getText();
        return ""; // Placeholder
    }

    /**
     * Example: Check if product is in stock (button says "Add to cart" not "Remove")
     * This is a GOOD use of XPath for conditional logic
     */
    public boolean isProductInStock(String productName) {
        String xpath = String.format(
            "//div[text()='%s']/ancestor::div[@class='inventory_item']//button[contains(text(), 'Add to cart')]",
            productName
        );
        // Would check if element exists
        return true; // Placeholder
    }
}
