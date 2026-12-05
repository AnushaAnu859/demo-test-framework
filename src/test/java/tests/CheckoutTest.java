package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void goToCheckout() {
        new LoginPage(driver).login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addToCart("sauce-labs-backpack");
        productsPage.openCart();

        new CartPage(driver).clickCheckout();
        checkoutPage = new CheckoutPage(driver);
    }

    @Test
    public void completeCheckoutShowsConfirmation() {
        checkoutPage.fillDetails("Anusha", "N", "560023");
        checkoutPage.clickContinue();
        Assert.assertEquals(checkoutPage.getPageTitle(), "Checkout: Overview");

        checkoutPage.clickFinish();
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }

    @Test
    public void missingFirstNameShowsError() {
        checkoutPage.fillDetails("", "N", "560023");
        checkoutPage.clickContinue();
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"));
    }
}