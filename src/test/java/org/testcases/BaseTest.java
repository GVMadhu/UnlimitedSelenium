package org.testcases;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected String baseUrl = "https://www.saucedemo.com/";

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        // 🔹 Setup Chrome Options but use Brave browser binary
        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Users\\Lenovo\\AppData\\Local\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

        // (Optional) Incognito Mode
        options.addArguments("--incognito");

        // (Optional) Disable password prompts
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-features=PasswordLeakDetection,OptimizationGuideModelDownloading,PasswordCheck");

        // Launch Brave using ChromeDriver
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(baseUrl);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }
}
