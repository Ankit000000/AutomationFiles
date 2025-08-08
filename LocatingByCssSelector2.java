package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.testng.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LocatingByCssSelector2 {
	WebDriver driver;
	
  @Test
  public void byIdLocatorExample() {
	  WebElement bestSellersLink = driver.findElement(By.cssSelector("a[href='/gp/bestsellers/?ref_=nav_cs_bestsellers']"));
	  bestSellersLink.click();
	  
	  Assert.assertEquals(driver.getTitle(), "Amazon.in Bestsellers: The most popular items on Amazon");
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://www.amazon.in/");
      
      driver.manage().window().maximize();
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
