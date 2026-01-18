package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckoutCompletePage {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutCompletePage.class);
    private WebDriver driver;

    private By completeHeader = By.className("complete-header");

    /**
     * Constructor for CheckoutCompletePage.
     * @param driver The WebDriver instance.
     */
    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Retrieves the header text displayed on the checkout complete page.
     * @return The text of the completion header.
     */
    public String getCompleteHeaderText() {
        logger.info("Getting checkout complete header text.");
        return driver.findElement(completeHeader).getText();
    }
}
