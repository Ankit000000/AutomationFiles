package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.*;


public class NavigationTest {
	
	WebDriver driver;

  @Test
  public void navigateToAUrl() {
	  // navigate to the web site
      driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	  
      // Validate page title
      Assert.assertEquals(driver.getTitle(), "JPetStore Demo");
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  // set path of Chrome-driver executable        
	  System.setProperty("webdriver.chrome.driver", "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
	  
	  // ./src/test/resources/drivers/chromedriver-win64/chromedriver.exe
	  // C:\Dependencies\chromedriver-win64/chromedriver.exe
	  
      // initialize new WebDriver session        
	  driver = new ChromeDriver();
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
