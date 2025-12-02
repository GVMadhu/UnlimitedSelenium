package org.testcases;

import org.testcases.pages.HomePage;
import org.testcases.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;


    public class LoginTest extends BaseTest {

        @Test(description = "Verify user can login with valid credentials")
        public void testLogin() {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("standard_user", "secret_sauce");

            HomePage homePage = new HomePage(driver);
            Assert.assertTrue(homePage.isLoaded(), "Home page should be visible after login");
        }
    }

