package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.testng.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class UsingKeysClass {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	  WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	  
	  searchBox.sendKeys(Keys.chord(Keys.SHIFT, "asus rog strix"));
	  searchBox.submit();
	  
	  Assert.assertEquals(driver.getTitle(), "Amazon.in : ASUS ROG STRIX");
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
