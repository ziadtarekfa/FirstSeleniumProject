package org.example.tests.login;

import org.example.pageobjects.LoginPage;
import org.example.pageobjects.SuccessfulLoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginTests {

    private WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = new ChromeDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        driver.quit();
    }

    @Test(groups = {"positive", "smoke", "regression"})
    public void testLoginFunctionality() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        SuccessfulLoginPage successfulLoginPage = loginPage.login("student", "Password123");

        successfulLoginPage.load();

        String expectedUrl = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(successfulLoginPage.getCurrentUrl(), expectedUrl);
        String expectedMessage = "Congratulations student. You successfully logged in!";
        Assert.assertTrue(successfulLoginPage.getPageSource().contains(expectedMessage));

        //Verify button Log out is displayed on the new page
        Assert.assertTrue(successfulLoginPage.isLogoutButtonDisplayed());

    }

    @Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"negative", "regression"})
    public void negativeLoginTest(String username, String password, String expectedErrorMessage) throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        loginPage.login(username, password);

        Assert.assertEquals(loginPage.getErrorMessage(), expectedErrorMessage);
    }

}
