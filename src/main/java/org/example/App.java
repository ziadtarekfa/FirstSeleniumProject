package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://selectorshub.com/xpath-practice-page/");
//*[@id="shub74"]
        WebElement email =  driver.findElement(By.xpath("//input[@title='Email']"));
        WebElement password =  driver.findElement(By.cssSelector("input[placeholder='Enter Password']"));
        WebElement company =  driver.findElement(By.name("company"));
        WebElement mobileNo =  driver.findElement(By.name("mobile number"));


        WebElement country = driver.findElement(By.cssSelector("label input[type='text']"));

        WebElement submit =  driver.findElement(By.xpath("//button[@value='Submit']"));

        WebElement link = driver.findElement(By.linkText("SelectorsHub Youtube Channel"));

        email.sendKeys("hello@gmail.com");
        password.sendKeys("12345");
        company.sendKeys("Microsoft");
        mobileNo.sendKeys("1234567890");
        country.sendKeys("albania");
        submit.click();

        link.click();
    }


}
