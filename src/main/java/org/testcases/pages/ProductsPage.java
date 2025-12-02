package org.testcases.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    private WebDriver driver;
    private By productsPageTitle = By.cssSelector(".app_logo");
    private By t_shirtIsPresent = By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']");
    private By addToCart= By.cssSelector("#add-to-cart-sauce-labs-bolt-t-shirt");
    private By cart= By.cssSelector(".shopping_cart_link");
    private By check_out=By.cssSelector("#checkout");
    private By firstName= By.cssSelector("#first-name");
    private By last_name= By.cssSelector("#last-name");
    private By postalCode = By.cssSelector("#postal-code");
    private By cont= By.cssSelector("#continue");
    private By finish= By.cssSelector("#finish");
    private By complete = By.cssSelector(".complete-header");

    public ProductsPage(WebDriver driver){
        this.driver=driver;
    }
    public String getTitle() {
       String Title = driver.findElement(productsPageTitle).getText();
        return Title;
    }
    public void addTshirtToCart() {
        driver.findElement(t_shirtIsPresent).isDisplayed();
        driver.findElement(addToCart).click();
        driver.findElement(cart).click();
    }
    public void checkoutProduct(String fName, String lName, String pCode) {
        driver.findElement(check_out).click();
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(last_name).sendKeys(lName);
        driver.findElement(postalCode).sendKeys(pCode);
        driver.findElement(cont).click();
        driver.findElement(finish).click();
    }
    public String getOrderSuccessMessage() {
        return driver.findElement(complete).getText();
    }

}
