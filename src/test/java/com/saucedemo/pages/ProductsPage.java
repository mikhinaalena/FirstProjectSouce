package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class ProductsPage {

    private static final Logger logger = LoggerFactory.getLogger(ProductsPage.class);
    private WebDriver driver;

    private By pageTitle = By.className("title");
    private By shoppingCartLink = By.className("shopping_cart_link");
    private By productItems = By.className("inventory_item");

    /**
     * Constructor for ProductsPage.
     * @param driver The WebDriver instance.
     */
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Retrieves the title of the products page.
     * @return The text of the page title.
     */
    public String getPageTitle() {
        logger.info("Getting page title.");
        return driver.findElement(pageTitle).getText();
    }

    /**
     * Clicks on the shopping cart icon to navigate to the cart page.
     */
    public void goToCart() {
        logger.info("Navigating to cart.");
        driver.findElement(shoppingCartLink).click();
    }

    /**
     * Adds an item to the cart by its name.
     * @param itemName The name of the item to add.
     */
    public void addItemToCartByName(String itemName) {
        logger.info("Adding item to cart: {}", itemName);
        driver.findElement(By.xpath("//div[text()='" + itemName + "']/ancestor::div[@class='inventory_item']//button")).click();
    }

    /**
     * Removes an item from the cart by its name directly from the products page.
     * @param itemName The name of the item to remove.
     */
    public void removeItemFromCartByName(String itemName) {
        logger.info("Removing item from cart: {}", itemName);
        driver.findElement(By.xpath("//div[text()='" + itemName + "']/ancestor::div[@class='inventory_item']//button[text()='Remove']")).click();
    }
}
