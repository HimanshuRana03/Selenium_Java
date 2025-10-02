package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 Test case
 1)launch the browser
 open url 
 validate title
 close browser
 */
public class First {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://demo.opencart.com/");
        System.out.println("The title of the webpage is "+driver.getTitle());
        driver.quit();
    }
}
