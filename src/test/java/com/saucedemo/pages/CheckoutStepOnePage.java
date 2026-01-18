package com.saucedemo.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class CheckoutStepOnePage {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutStepOnePage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");

    /**
     * Constructor for CheckoutStepOnePage.
     * @param driver The WebDriver instance.
     */
    public CheckoutStepOnePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Enters the first name into the first name field.
     * @param firstName The first name to enter.
     */
    public void enterFirstName(String firstName) {
        logger.info("Entering first name: {}", firstName);
        wait.until(ExpectedConditions.elementToBeClickable(firstNameField)).sendKeys(firstName);
    }

    /**
     * Enters the last name into the last name field.
     * @param lastName The last name to enter.
     */
    public void enterLastName(String lastName) {
        logger.info("Entering last name: {}", lastName);
        wait.until(ExpectedConditions.elementToBeClickable(lastNameField)).sendKeys(lastName);
    }

    /**
     * Enters the postal code into the postal code field.
     * @param postalCode The postal code to enter.
     */
    public void enterPostalCode(String postalCode) {
        logger.info("Entering postal code: {}", postalCode);
        wait.until(ExpectedConditions.elementToBeClickable(postalCodeField)).sendKeys(postalCode);
    }

    /**
     * Clicks the continue button to proceed to the next checkout step.
     */
    public void clickContinue() {
        logger.info("Clicking continue button.");
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /**
     * Fills in the shipping information fields and clicks the continue button.
     * @param firstName The first name for shipping.
     * @param lastName The last name for shipping.
     * @param postalCode The postal code for shipping.
     */
    public void fillShippingInformation(String firstName, String lastName, String postalCode) {
        logger.info("Filling shipping information.");
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        clickContinue();
    }

    /**
     * Waits for the checkout step one page to be loaded and ready for interaction.
     */
    @Step("Wait for Checkout Step One Page to load")
    public void waitForPageToLoad() {
        logger.info("Waiting for checkout step one page to load.");
        wait.until(ExpectedConditions.elementToBeClickable(firstNameField));
    }
}
