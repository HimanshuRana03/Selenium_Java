package com.example;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 1)get methods
 get(url)
 getTitle()
 getCurrentUrl()
 getWindowHandle()->return the id of the single browser window
 getWindowHandles()->returns the ids of the multiple browser windows
 2)conditinal methods

 3)browser methods
 4)navigational methods
 5)wait methods
 */
public class Webdriver_methods {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        String title=driver.getTitle();
        System.out.println("The title of the page is "+title);
        System.out.println("The current url is"+driver.getCurrentUrl());
        String windowid=driver.getWindowHandle();
        System.out.println("window id is "+windowid);
        Thread.sleep(3000);
driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
Set<String>collect=driver.getWindowHandles();
for(String id:collect)
{
System.out.println(id);
}


//conditional->access these commands through webelement
//isDisplayed,isEnabled,isSelected inko karke dekhna


//browser methods->close and quit

driver.quit();


    }
}
