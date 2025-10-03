package com.example;

//import java.util.*;

import org.openqa.selenium.By;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 we can identify variious elements on the web usig locators
 the are the addresses that specify a web element uniquely within the page
 Locators->id,name,classname,linktext,partiallinktext,tagname
 customised locatos->
 css selectos->tag and id,tag and class,tag and attribute,tag class and attribute
 xpath->relative and absolute

 */
public class Locators {
   public static void main(String[] args) {
    WebDriver driver=new ChromeDriver();
   /*  driver.get("https://demo.opencart.com/");
    driver.manage().window().maximize();
 
    driver.findElement(By.name("search")).sendKeys("Himanshu");
    driver.findElement(By.id("header-cart")).isDisplayed();
    driver.findElement(By.linkText("Tablets")).click();
    driver.findElement(By.linkText("Soft")).click();//partial value diya hai Software ki jagha Soft
    //for multiple elements like for classname and tag using findelements
    List<WebElement>links=driver.findElements(By.className("list-inline-item"));
    System.out.println("The number of links are"+links.size());
    
    List<WebElement>tags=driver.findElements(By.tagName("a"));
    System.out.println("The number of tags "+tags.size());
    //driver.close();
    //findelements
    //->multiple elements
    //findelement
    //->single element

    //find elements se bhi single element le sakte hai par phir bhi return type list hi rahega
    //if the locator with any webelements then findelement exception throw karega nosuchelment whereas findelements return 0 karega kyuki wo toh list hai na

*/
    //css Selectors
/*
 tag id-> tag#id
 tag class-> tag.classname
 tag attribute-> tag[attribute="value"]
 tag class attribute-> tag.classname[attribute="value"]
 */
driver.get("https://demo.nopcommerce.com/");
driver.manage().window().maximize();
//yaha pe bina tag ke bhi chala sakte hai ek baar input ke dekhna
//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Apple iCam");
//driver.findElement(By.cssSelector("button.button-1 search-box-button")).click();
driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Apple iCam");
} 
}
