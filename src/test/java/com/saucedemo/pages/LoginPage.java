package com.saucedemo.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPage {

    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);

    private WebDriver driver;

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    /**
     * Constructor for LoginPage.
     * @param driver The WebDriver instance.
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Enters the username into the username field.
     * @param username The username to enter.
     */
    @Step("Enter username: {username}")
    public void enterUsername(String username) {
        logger.info("Entering username: {}", username);
        driver.findElement(usernameField).sendKeys(username);
    }

    /**
     * Enters the password into the password field.
     * @param password The password to enter.
     */
    @Step("Enter password")
    public void enterPassword(String password) {
        logger.info("Entering password");
        driver.findElement(passwordField).sendKeys(password);
    }

    /**
     * Clicks the login button.
     */
    @Step("Click login button")
    public void clickLoginButton() {
        logger.info("Clicking login button.");
        driver.findElement(loginButton).click();
    }

    /**
     * Performs the login action with the given username and password.
     * @param username The username to use for login.
     * @param password The password to use for login.
     */
    @Step("Login as user: {username}")
    public ProductsPage login(String username, String password) {
        logger.info("Logging in with username: {}", username);
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return new ProductsPage(driver);
    }
}
