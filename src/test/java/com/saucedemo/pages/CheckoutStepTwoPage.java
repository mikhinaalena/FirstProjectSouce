package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckoutStepTwoPage {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutStepTwoPage.class);
    private WebDriver driver;

    private By itemName = By.className("inventory_item_name");
    private By finishButton = By.id("finish");
    private By totalLabel = By.className("summary_total_label");

    /**
     * Constructor for CheckoutStepTwoPage.
     * @param driver The WebDriver instance.
     */
    public CheckoutStepTwoPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Retrieves the name of the item displayed on the checkout overview page.
     * @return The name of the item.
     */
    public String getItemName() {
        logger.info("Getting item name from checkout overview.");
        return driver.findElement(itemName).getText();
    }
    
    /**
     * Retrieves the total price displayed on the checkout overview page.
     * @return The total price as a String.
     */
    public String getTotalPrice() {
        logger.info("Getting total price from checkout overview.");
        return driver.findElement(totalLabel).getText();
    }

    /**
     * Clicks the finish button to complete the checkout process.
     */
    public void clickFinish() {
        logger.info("Clicking finish button.");
        driver.findElement(finishButton).click();
    }
}
