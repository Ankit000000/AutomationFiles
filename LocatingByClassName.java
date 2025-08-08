package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.testng.Assert;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LocatingByClassName {
	WebDriver driver;
	
  @Test
  public void byIdLocatorExample() {
	  WebElement searchBox = driver.findElement(By.className("searchformInput"));
	  searchBox.sendKeys("Mouse Pad");
	  
	  WebElement searchButton = driver.findElement(By.className("searchformButton"));
	  searchButton.click();
	  
	  Assert.assertEquals(driver.getTitle(), "We've got 55 results for Mouse Pad");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://www.snapdeal.com/");
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
