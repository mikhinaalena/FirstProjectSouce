package com.saucedemo.tests;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutStepOnePage;
import com.saucedemo.pages.CheckoutStepTwoPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import io.qameta.allure.Description;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class SauceDemoTests extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(SauceDemoTests.class);

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutStepOnePage checkoutStepOnePage;
    private CheckoutStepTwoPage checkoutStepTwoPage;
    private CheckoutCompletePage checkoutCompletePage;

    /**
     * Initializes all page objects before each test method.
     */
    @BeforeMethod
    public void initializePages() {
        logger.info("Initializing page objects.");
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        checkoutStepOnePage = new CheckoutStepOnePage(driver);
        checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
        checkoutCompletePage = new CheckoutCompletePage(driver);
    }

    /**
     * Tests the user login functionality with valid credentials.
     * Verifies that the user is redirected to the products page after successful login.
     */
    @Test(description = "User Login Test")
    @Description("Tests the user login functionality with valid credentials. Verifies that the user is redirected to the products page after successful login.")
    public void testLogin() {
        logger.info("Executing testLogin.");
        productsPage = loginPage.login("standard_user", "secret_sauce");
        Assert.assertEquals(productsPage.getPageTitle(), "Products", "Login failed or page title is incorrect.");
        logger.info("testLogin finished.");
    }

    /**
     * Tests adding a single item to the shopping cart.
     * Verifies that the selected item appears in the cart.
     */
    @Test(description = "Add Single Item to Cart Test")
    @Description("Tests adding a single item to the shopping cart. Verifies that the selected item appears in the cart.")
    public void testAddSingleItemToCart() {
        logger.info("Executing testAddSingleItemToCart.");
        productsPage = loginPage.login("standard_user", "secret_sauce");
        productsPage.addItemToCartByName("Sauce Labs Backpack");
        productsPage.goToCart();
        Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Backpack"), "Item was not added to the cart.");
        logger.info("testAddSingleItemToCart finished.");
    }

    /**
     * Tests adding multiple items to the shopping cart.
     * Verifies that all selected items appear in the cart.
     */
    @Test(description = "Add Multiple Items to Cart Test")
    @Description("Tests adding multiple items to the shopping cart. Verifies that all selected items appear in the cart.")
    public void testAddMultipleItemsToCart() {
        logger.info("Executing testAddMultipleItemsToCart.");
        productsPage = loginPage.login("standard_user", "secret_sauce");
        productsPage.addItemToCartByName("Sauce Labs Backpack");
        productsPage.addItemToCartByName("Sauce Labs Bike Light");
        productsPage.goToCart();
        List<String> cartItems = cartPage.getCartItemNames();
        Assert.assertTrue(cartItems.contains("Sauce Labs Backpack"), "Backpack not in cart.");
        Assert.assertTrue(cartItems.contains("Sauce Labs Bike Light"), "Bike Light not in cart.");
        logger.info("testAddMultipleItemsToCart finished.");
    }

    /**
     * Tests removing an item from the shopping cart.
     * Verifies that the item is no longer present in the cart after removal.
     */
    @Test(description = "Remove Item from Cart Test")
    @Description("Tests removing an item from the shopping cart. Verifies that the item is no longer present in the cart after removal.")
    public void testRemoveItemFromCart() {
        logger.info("Executing testRemoveItemFromCart.");
        productsPage = loginPage.login("standard_user", "secret_sauce");
        productsPage.addItemToCartByName("Sauce Labs Onesie");
        productsPage.goToCart();
        Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Onesie"), "Item was not added before removal attempt.");
        cartPage.removeItemFromCart("Sauce Labs Onesie");
        Assert.assertFalse(cartPage.isItemInCart("Sauce Labs Onesie"), "Item was not successfully removed.");
        logger.info("testRemoveItemFromCart finished.");
    }

    /**
     * Tests the complete end-to-end checkout process, from login to order completion.
     * Verifies item presence in cart, shipping information submission, and final order confirmation.
     */
    @Test(description = "End-to-End Checkout Test")
    @Description("Tests the complete end-to-end checkout process, from login to order completion. Verifies item presence in cart, shipping information submission, and final order confirmation.")
    public void testEndToEndCheckout() {
        logger.info("Executing testEndToEndCheckout.");
        // Login
        productsPage = loginPage.login("standard_user", "secret_sauce");

        // Add item to cart
        productsPage.addItemToCartByName("Sauce Labs Fleece Jacket");
        productsPage.goToCart();

        // Verify item in cart and proceed to checkout
        Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Fleece Jacket"), "Jacket not in cart before checkout.");
        cartPage.checkout();

        // Wait for the checkout step one page to load
        checkoutStepOnePage.waitForPageToLoad();

        // Fill shipping information
        checkoutStepOnePage.fillShippingInformation("John", "Doe", "12345");

        // Verify item on overview page and finish
        Assert.assertEquals(checkoutStepTwoPage.getItemName(), "Sauce Labs Fleece Jacket", "Wrong item on checkout overview.");
        checkoutStepTwoPage.clickFinish();

        // Verify final confirmation message
        Assert.assertEquals(checkoutCompletePage.getCompleteHeaderText(), "Thank you for your order!", "Checkout was not completed successfully.");
        logger.info("testEndToEndCheckout finished.");
    }
}
