package org.testcases.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver ;

    private final By username= By.xpath("//input[@placeholder='Username']");
    private final By password= By.xpath("//input[@placeholder='Password']");
    private final By loginbutton =  By.id("login-button");

    public LoginPage(WebDriver driver ){
        this.driver= driver;
    }
    public void login(String user,String pass){
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginbutton).click();
        System.out.println("Login attempted for user: " + user);
    }

}
