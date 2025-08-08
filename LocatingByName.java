package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.testng.Assert;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LocatingByName {
	WebDriver driver;
	
  @Test
  public void byIdLocatorExample() {
	  WebElement searchBox = driver.findElement(By.name("keyword"));
	  searchBox.sendKeys("Bulldog");
	  searchBox.submit();
	  
	  Assert.assertEquals(driver.getTitle(), "Elevate you load-testing with OctoPerf!");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://petstore.octoperf.com/actions/Catalog.action");
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
