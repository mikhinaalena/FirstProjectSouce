package com.saucedemo.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    /**
     * Sets up the WebDriver, maximizes the browser window, and navigates to the base URL before each test method.
     */
    @BeforeMethod
    public void setUp(Method method) {
        logger.info("Starting test: " + method.getName());
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        logger.info("WebDriver initialized.");
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        logger.info("Navigated to https://www.saucedemo.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Initialize WebDriverWait with a 10-second timeout
    }

    /**
     * Quits the WebDriver after each test method, if the driver instance is not null.
     */
    @AfterMethod
    public void tearDown(Method method) {
        if (driver != null) {
            driver.quit();
            logger.info("WebDriver quit.");
        }
        logger.info("Finished test: " + method.getName());
    }
}
