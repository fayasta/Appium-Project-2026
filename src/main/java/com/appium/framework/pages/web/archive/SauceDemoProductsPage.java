package com.appium.framework.pages.web;

import com.appium.framework.pages.BasePage;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object for SauceDemo Products/Inventory Page
 * Displayed after successful login
 */
public class SauceDemoProductsPage extends BasePage {

    // Page title
    @FindBy(className = "title")
    private WebElement pageTitle;

    // Shopping cart badge (shows number of items)
    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    // Shopping cart link
    @FindBy(css = "div[id='shopping_cart_container'] a[data-test='shopping-cart-link']")
    private WebElement cartLink;

    // All product items
    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    // Add to cart buttons (all products)
    @FindBy(xpath = "//button[contains(@id, 'add-to-cart')]")
    private List<WebElement> addToCartButtons;

    // Specific product "Add to cart" buttons by product name
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addToCartBackpack;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    private WebElement addToCartBikeLight;

    @FindBy(id = "add-to-cart-sauce-labs-bolt-t-shirt")
    private WebElement addToCartBoltTShirt;

    @FindBy(id = "add-to-cart-sauce-labs-fleece-jacket")
    private WebElement addToCartFleeceJacket;

    @FindBy(id = "add-to-cart-sauce-labs-onesie")
    private WebElement addToCartOnesie;

    @FindBy(id = "add-to-cart-test.allthethings()-t-shirt-(red)")
    private WebElement addToCartRedTShirt;

    // Remove from cart buttons (appear after adding to cart)
    @FindBy(xpath = "//button[contains(@id, 'remove')]")
    private List<WebElement> removeFromCartButtons;

    /**
     * Constructor
     *
     * @param driver AppiumDriver instance
     */
    public SauceDemoProductsPage(AppiumDriver driver) {
        super(driver);
    }

    /**
     * Get the page title text
     *
     * @return Page title text (should be "Products")
     */
    public String getPageTitle() {
        return getText(pageTitle, "Page Title");
    }

    /**
     * Check if products page is displayed
     *
     * @return true if page title is displayed
     */
    public boolean isProductsPageDisplayed() {
        return isElementDisplayed(pageTitle, "Products Page Title");
    }

    /**
     * Get number of items in cart
     *
     * @return Number of items in cart, or 0 if badge not displayed
     */
    public int getCartItemCount() {
        try {
            if (isElementDisplayed(cartBadge, "Cart Badge")) {
                String badgeText = getText(cartBadge, "Cart Badge");
                return Integer.parseInt(badgeText);
            }
        } catch (Exception e) {
            // Cart badge not displayed or error parsing
        }
        return 0;
    }

    /**
     * Click on shopping cart to go to cart page
     */
    public void clickShoppingCart() {
        scrollToElement(cartLink, "Shopping Cart Link");
        click(cartLink, "Shopping Cart Link");
    }

    /**
     * Add specific product to cart by name
     *
     * @param productName Name of the product
     */
    public void addProductToCart(String productName) {
        WebElement addButton = null;

        switch (productName.toLowerCase()) {
            case "sauce labs backpack":
            case "backpack":
                addButton = addToCartBackpack;
                break;
            case "sauce labs bike light":
            case "bike light":
                addButton = addToCartBikeLight;
                break;
            case "sauce labs bolt t-shirt":
            case "bolt t-shirt":
                addButton = addToCartBoltTShirt;
                break;
            case "sauce labs fleece jacket":
            case "fleece jacket":
                addButton = addToCartFleeceJacket;
                break;
            case "sauce labs onesie":
            case "onesie":
                addButton = addToCartOnesie;
                break;
            case "test.allthethings() t-shirt (red)":
            case "red t-shirt":
                addButton = addToCartRedTShirt;
                break;
            default:
                throw new IllegalArgumentException("Unknown product: " + productName);
        }
        scrollToElement(addButton, "Scroll to Add to Cart");
        click(addButton, "Add to Cart - " + productName);
    }

    /**
     * Add first product to cart
     */
    public void addFirstProductToCart() {
        if (!addToCartButtons.isEmpty()) {
            click(addToCartButtons.get(0), "First Add to Cart Button");
        } else {
            throw new RuntimeException("No products available to add to cart");
        }
    }

    /**
     * Add multiple products to cart by index (0-based)
     *
     * @param productIndex Index of the product (0 = first product)
     */
    public void addProductToCartByIndex(int productIndex) {
        if (productIndex >= 0 && productIndex < addToCartButtons.size()) {
            click(addToCartButtons.get(productIndex), "Add to Cart - Product " + (productIndex + 1));
        } else {
            throw new IndexOutOfBoundsException("Product index " + productIndex + " is out of bounds");
        }
    }

    /**
     * Get total number of products displayed
     *
     * @return Number of products
     */
    public int getProductCount() {
        return productItems.size();
    }

    /**
     * Verify product is added to cart (button changes to "Remove")
     *
     * @param productName Name of the product
     * @return true if product has been added (Remove button is displayed)
     */
    public boolean isProductAddedToCart(String productName) {
        // After adding to cart, the button id changes from "add-to-cart-*" to "remove-*"
        String removeButtonId = getRemoveButtonId(productName);

        try {
            WebElement removeButton = driver.findElement(org.openqa.selenium.By.id(removeButtonId));
            return removeButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get the "Remove" button ID based on product name
     *
     * @param productName Name of the product
     * @return Remove button ID
     */
    private String getRemoveButtonId(String productName) {
        switch (productName.toLowerCase()) {
            case "sauce labs backpack":
            case "backpack":
                return "remove-sauce-labs-backpack";
            case "sauce labs bike light":
            case "bike light":
                return "remove-sauce-labs-bike-light";
            case "sauce labs bolt t-shirt":
            case "bolt t-shirt":
                return "remove-sauce-labs-bolt-t-shirt";
            case "sauce labs fleece jacket":
            case "fleece jacket":
                return "remove-sauce-labs-fleece-jacket";
            case "sauce labs onesie":
            case "onesie":
                return "remove-sauce-labs-onesie";
            case "test.allthethings() t-shirt (red)":
            case "red t-shirt":
                return "remove-test.allthethings()-t-shirt-(red)";
            default:
                return "";
        }
    }
}
