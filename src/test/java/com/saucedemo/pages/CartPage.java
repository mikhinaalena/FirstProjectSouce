package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage {

    private static final Logger logger = LoggerFactory.getLogger(CartPage.class);
    private WebDriver driver;

    private By cartItems = By.className("cart_item");
    private By itemName = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");
    private By removeButton = By.xpath("//button[text()='Remove']");

    /**
     * Constructor for CartPage.
     * @param driver The WebDriver instance.
     */
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Retrieves a list of all WebElements representing items in the cart.
     * @return A list of WebElement objects, each representing a cart item.
     */
    public List<WebElement> getCartItems() {
        logger.info("Getting all cart items.");
        return driver.findElements(cartItems);
    }

    /**
     * Retrieves a list of names of all items currently in the cart.
     * @return A List of String containing the names of the cart items.
     */
    public List<String> getCartItemNames() {
        logger.info("Getting all cart item names.");
        return getCartItems().stream()
                .map(item -> item.findElement(itemName).getText())
                .collect(Collectors.toList());
    }

    /**
     * Checks if a specific item is present in the cart.
     * @param expectedItemName The name of the item to check for.
     * @return true if the item is found in the cart, false otherwise.
     */
    public boolean isItemInCart(String expectedItemName) {
        boolean isPresent = getCartItemNames().contains(expectedItemName);
        logger.info("Checking if item '{}' is in cart: {}", expectedItemName, isPresent);
        return isPresent;
    }
    
    /**
     * Removes a specific item from the cart.
     * @param itemName The name of the item to remove.
     */
    public void removeItemFromCart(String itemName) {
        logger.info("Removing item from cart: {}", itemName);
        WebElement itemToRemove = driver.findElement(By.xpath("//div[text()='" + itemName + "']/ancestor::div[@class='cart_item']//button"));
        itemToRemove.click();
    }

    /**
     * Clicks the checkout button to proceed to the next step of the checkout process.
     */
    public void checkout() {
        logger.info("Clicking checkout button.");
        driver.findElement(checkoutButton).click();
    }
}
