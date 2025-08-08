package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.testng.Assert;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LocatingById {
	WebDriver driver;
	
  @Test
  public void byIdLocatorExample() {
	  WebElement searchBox = driver.findElement(By.id("searchBox"));
	  searchBox.sendKeys("Learning");
	  searchBox.submit();
	  
	  Assert.assertEquals(driver.getTitle(), "Learning JavaScript");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://demoqa.com/books");
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
