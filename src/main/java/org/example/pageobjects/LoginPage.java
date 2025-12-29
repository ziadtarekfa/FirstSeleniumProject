package org.example.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    private final By userNameInputLocator = By.id("username");
    private final By passwordInputLocator = By.id("password");
    private final By submitButtonLocator = By.id("submit");
    private final By errorMessageLocator = By.id("error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void visit() {
        super.visit("https://practicetestautomation.com/practice-test-login/");
    }


    public SuccessfulLoginPage login(String username, String password) {
        driver.findElement(userNameInputLocator).sendKeys(username);
        driver.findElement(passwordInputLocator).sendKeys(password);
        driver.findElement(submitButtonLocator).click();
        return new SuccessfulLoginPage(driver);
    }

    public String getErrorMessage() {
        WebElement errorMessageElement = waitForElement(errorMessageLocator);
        return errorMessageElement.getText();
    }
}
