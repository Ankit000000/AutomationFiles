package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.testng.Assert;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LocatingByPartialLinkText {
	WebDriver driver;
	
  @Test
  public void byIdLocatorExample() {
	  WebElement MxPlayerLink = driver.findElement(By.partialLinkText("Player"));
	  MxPlayerLink.click();
	  
	  Assert.assertEquals(driver.getTitle(), "Amazon miniTV - Watch Free Web Series, Movies, Short Films & K-Dramas Online");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://www.amazon.in/");
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
