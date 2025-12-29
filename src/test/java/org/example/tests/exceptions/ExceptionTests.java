package org.example.tests.exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ExceptionTests {

    private WebDriver driver;
    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");
    }
    @AfterMethod(alwaysRun = true)
    public void afterMethod(){
        driver.quit();
    }

    @Test
    public void noSuchElementException(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement addButton = driver.findElement(By.id("add_btn"));
        addButton.click();
        WebElement rowTwoInput =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#row2 input")));

        Assert.assertTrue(rowTwoInput.isDisplayed(),"Row 2 input is not displayed");
    }

    @Test
    public void timeoutException(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        WebElement addButton = driver.findElement(By.id("add_btn"));
        addButton.click();
        WebElement rowTwoInput =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#row2 input")));

        Assert.assertTrue(rowTwoInput.isDisplayed(),"Row 2 input is not displayed");
    }

}
