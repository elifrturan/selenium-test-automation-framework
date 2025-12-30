package com.examples.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class TrendyolSearchAndCartTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-geolocation");
        options.addArguments("--disable-infobars");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test//(invocationCount = 2)
    public void test01() {
        driver.get("https://www.trendyol.com/");

        driver.findElement(By.id("onetrust-accept-btn-handler")).click();
        driver.findElement(By.xpath("//*[@id=\"suggestions\"]/div/div/input")).sendKeys("iPhone" + Keys.ENTER);
        WebElement resulstWe = driver.findElement(By.className("search-title"));
        Assert.assertTrue(resulstWe.isDisplayed());
    }

    @Test
    public void test02(){
        String firstWindowHandle = driver.getWindowHandle();

        driver.findElement(By.xpath("//a[@data-product-index='0']")).click();

        for(String windowHandle : driver.getWindowHandles()) {
            if(!windowHandle.equals(firstWindowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        WebElement productTitle = driver.findElement(By.cssSelector("h1"));
        Assert.assertTrue(productTitle.isDisplayed());

        driver.findElement(By.className("onboarding-tour__overlay")).click();
        driver.findElement(By.className("add-to-cart-button")).click();
        String count = driver.findElement(By.className("basket-item-count")).getText();
        Assert.assertFalse(count.equals(0));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
