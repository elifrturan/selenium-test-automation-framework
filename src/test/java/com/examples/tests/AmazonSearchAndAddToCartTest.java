package com.examples.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class AmazonSearchAndAddToCartTest {
    WebDriver driver;
    @Parameters({"browser"})
    @BeforeClass
    public void setUp(String browser) {
        switch (browser) {
            case "chrome" :
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "edge" :
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Invalid browser value");
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void test01() {
        driver.get("https://www.amazon.com.tr/");

        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone" + Keys.ENTER);
        WebElement resultsWe = driver.findElement(By.id("result"));
        Assert.assertTrue(resultsWe.isDisplayed());
    }

    @Test(dependsOnMethods = "test01")
    public void test02() {
        driver.findElement(By.id("sp-cc-accept")).click();
        driver.findElement(By.xpath("//div[@data-index='5']")).click();
        driver.findElement(By.id("add-to-cart-button")).click();
        String count = driver.findElement(By.id("nav-cart-count")).getText();
        Assert.assertFalse(count.equals(0));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
