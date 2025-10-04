package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class E2ETest extends BaseTest {

    @Test
    public void endToEndPurchaseTest() {
        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // 2. Add item to cart from Products Page
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.goToCart();

        // 3. Go to checkout from Cart Page
        CartPage cartPage = new CartPage(driver);
        cartPage.goToCheckout();

        // 4. Fill checkout info and complete purchase
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillCheckoutInfo("Test", "User", "12345");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        // 5. Verify the success message
        String expectedMessage = "Thank you for your order!";
        Assert.assertEquals(checkoutPage.getSuccessMessage(), expectedMessage);
    }
}