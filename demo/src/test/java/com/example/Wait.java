package com.example;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 implicit->ek baar likhna hai after creating the driver instance , till you close the driver it is alive
 ,explicit(also fluent wait)-> phele declaration then use , specific to webpage hota ya phir webelement,
 thread.sleep->java method
 advantage->easy to use
 disadvantage->if the time is not sufficient then it will get exception,  multiple times we have give thread.sleep to wait for an element


 ellement no found exception->locator is wrong
 nosuchelement exception->synchronization problem
 */
public class Wait {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait mywait= new WebDriverWait(driver, Duration.ofSeconds(5));//declaration
       
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        //Thread.sleep(5000);
        WebElement ele= mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
        ele.sendKeys("Admin");
        //driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
    driver.close();
    }

}
