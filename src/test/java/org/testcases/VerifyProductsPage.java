package org.testcases;

import org.testcases.pages.LoginPage;
import org.testcases.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class VerifyProductsPage extends BaseTest{
    private LoginPage loginPage;
    private ProductsPage productsPage;

    @BeforeMethod
    public void setupTest() {
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }
    @Test
    public void verifyTitle() {
        String title = productsPage.getTitle();
        Assert.assertEquals(title, "Swag Labs");
    }

    @Test
    public void verifyCheckoutFlow() {
        productsPage.addTshirtToCart();
        productsPage.checkoutProduct("Ramesh", "R", "500000");
        String msg = productsPage.getOrderSuccessMessage();
        Assert.assertEquals(msg, "Thank you for your order!");
    }
}
