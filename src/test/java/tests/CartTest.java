package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {
    private ProductsPage productsPage;

    @BeforeMethod
    public void loginFirst() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test
    public void addingOneItemShowsBadgeOfOne() {
        productsPage.addToCart("sauce-labs-backpack");
        Assert.assertEquals(productsPage.getCartBadgeCount(), "1");
    }

    @Test
    public void addingTwoItemsShowsBadgeOfTwo() {
        productsPage.addToCart("sauce-labs-backpack");
        productsPage.addToCart("sauce-labs-bike-light");
        Assert.assertEquals(productsPage.getCartBadgeCount(), "2");
    }

    @Test
    public void cartShowsTheAddedItem() {
        productsPage.addToCart("sauce-labs-backpack");
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart");
        Assert.assertTrue(cartPage.getItemNames().contains("Sauce Labs Backpack"));
    }

    @Test
    public void removingItemEmptiesTheCart() {
        productsPage.addToCart("sauce-labs-backpack");
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeItem("sauce-labs-backpack");
        Assert.assertTrue(cartPage.isCartEmpty());
    }
}