package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.testng.Assert;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;


public class Log4jExample {
	WebDriver driver;
	
	private static final Logger logger = LogManager.getLogger(Log4jExample.class);
	
  @Test
  public void mainTestingFunction() {

	  logger.info("Starting the test: byIdLocatorExample");

	  WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	  logger.debug("Located search box element");

	  searchBox.sendKeys("Lenovo log RTX 4050");
	  logger.info("Entered search query");

	  searchBox.submit();
	  logger.info("Submitted search");

	  String expectedTitle = "Amazon.in : Lenovo log RTX 4050";
	  String actualTitle = driver.getTitle();
	  logger.info("Page title: " + actualTitle);

	  Assert.assertEquals(actualTitle, expectedTitle);
	  logger.info("Test passed");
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
