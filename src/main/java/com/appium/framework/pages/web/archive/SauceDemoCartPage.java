package com.appium.framework.pages.web;

import com.appium.framework.pages.BasePage;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object for SauceDemo Shopping Cart Page
 * Handles cart items and checkout process
 */
public class SauceDemoCartPage extends BasePage {

    // Page title
    @FindBy(className = "title")
    private WebElement pageTitle;

    // Cart items
    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    // Cart item names
    @FindBy(className = "inventory_item_name")
    private List<WebElement> cartItemNames;

    // Cart item prices
    @FindBy(className = "inventory_item_price")
    private List<WebElement> cartItemPrices;

    // Continue Shopping button
    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    // Checkout button
    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    // Remove buttons
    @FindBy(xpath = "//button[contains(@id, 'remove')]")
    private List<WebElement> removeButtons;

    // Checkout form fields (on checkout step 1)
    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    // Continue button (checkout step 1)
    @FindBy(id = "continue")
    private WebElement continueButton;

    // Cancel button
    @FindBy(id = "cancel")
    private WebElement cancelButton;

    // Finish button (checkout step 2)
    @FindBy(id = "finish")
    private WebElement finishButton;

    // Order complete message
    @FindBy(className = "complete-header")
    private WebElement orderCompleteHeader;

    @FindBy(className = "complete-text")
    private WebElement orderCompleteText;

    // Back to products button (after order complete)
    @FindBy(id = "back-to-products")
    private WebElement backToProductsButton;

    // Error message
    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement errorMessage;

    /**
     * Constructor
     *
     * @param driver AppiumDriver instance
     */
    public SauceDemoCartPage(AppiumDriver driver) {
        super(driver);
    }

    /**
     * Get page title
     *
     * @return Page title text (should be "Your Cart")
     */
    public String getPageTitle() {
        return getText(pageTitle, "Cart Page Title");
    }

    /**
     * Check if cart page is displayed
     *
     * @return true if on cart page
     */
    public boolean isCartPageDisplayed() {
        return isElementDisplayed(pageTitle, "Cart Page Title");
    }

    /**
     * Get number of items in cart
     *
     * @return Number of cart items
     */
    public int getCartItemCount() {
        return cartItems.size();
    }

    /**
     * Get list of product names in cart
     *
     * @return List of product names
     */
    public List<String> getCartItemNames() {
        return cartItemNames.stream()
                .map(element -> element.getText())
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * Click Continue Shopping button
     */
    public void clickContinueShopping() {
        click(continueShoppingButton, "Continue Shopping Button");
    }

    /**
     * Click Checkout button
     */
    public void clickCheckout() {
        click(checkoutButton, "Checkout Button");
    }

    /**
     * Remove first item from cart
     */
    public void removeFirstItem() {
        if (!removeButtons.isEmpty()) {
            click(removeButtons.get(0), "Remove First Item Button");
        } else {
            throw new RuntimeException("No items in cart to remove");
        }
    }

    /**
     * Fill checkout information (Step 1)
     *
     * @param firstName First name
     * @param lastName  Last name
     * @param postalCode Postal/ZIP code
     */
    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        sendKeys(firstNameField, firstName, "First Name Field");
        sendKeys(lastNameField, lastName, "Last Name Field");
        sendKeys(postalCodeField, postalCode, "Postal Code Field");
    }

    /**
     * Click Continue button (checkout step 1)
     */
    public void clickContinue() {
        click(continueButton, "Continue Button");
    }

    /**
     * Click Cancel button
     */
    public void clickCancel() {
        click(cancelButton, "Cancel Button");
    }

    /**
     * Click Finish button (complete the order)
     */
    public void clickFinish() {
        click(finishButton, "Finish Button");
    }

    /**
     * Check if order is complete
     *
     * @return true if order complete message is displayed
     */
    public boolean isOrderComplete() {
        return isElementDisplayed(orderCompleteHeader, "Order Complete Header");
    }

    /**
     * Get order complete message
     *
     * @return Order complete message text
     */
    public String getOrderCompleteMessage() {
        return getText(orderCompleteHeader, "Order Complete Header");
    }

    /**
     * Click Back to Products button
     */
    public void clickBackToProducts() {
        click(backToProductsButton, "Back to Products Button");
    }

    /**
     * Complete full checkout process
     *
     * @param firstName First name
     * @param lastName  Last name
     * @param postalCode Postal code
     */
    public void completeCheckout(String firstName, String lastName, String postalCode) {
        clickCheckout();
        fillCheckoutInformation(firstName, lastName, postalCode);
        clickContinue();
        clickFinish();
    }

    /**
     * Verify item is in cart
     *
     * @param productName Product name to verify
     * @return true if product is in cart
     */
    public boolean isProductInCart(String productName) {
        return getCartItemNames().stream()
                .anyMatch(name -> name.equalsIgnoreCase(productName));
    }

    /**
     * Check if error message is displayed
     *
     * @return true if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage, "Error Message");
    }

    /**
     * Get error message text
     *
     * @return Error message text
     */
    public String getErrorMessage() {
        return getText(errorMessage, "Error Message");
    }
}
