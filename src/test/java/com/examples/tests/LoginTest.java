package com.examples.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void loginTest() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement button = driver.findElement((By.id("submit")));

        username.sendKeys("admin");
        password.sendKeys("Password123");
        button.click();
        String errorMessage = driver.findElement(By.id("error")).getText();
        softAssert.assertEquals(errorMessage, "Your username is invalid!");

        username.sendKeys("student");
        password.sendKeys("1234");
        button.click();
        errorMessage = driver.findElement(By.id("error")).getText();
        softAssert.assertEquals(errorMessage, "Your username is invalid!");

        username.sendKeys("student");
        password.sendKeys("Password123");
        button.click();

        WebElement successMessage = driver.findElement(By.className("post-title"));
        softAssert.assertTrue(successMessage.isDisplayed());
    }
}
