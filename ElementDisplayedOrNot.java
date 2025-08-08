package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ElementDisplayedOrNot {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	 
	  WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	  
	  WebElement invisibleElement = driver.findElement(By.id("nav-iss-attach"));
	  
	  System.out.println("The Search box is displayed : " + searchBox.isDisplayed());
	  System.out.println("The Invisible is displayed : " + invisibleElement.isDisplayed());
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://www.amazon.in/");
      
      driver.manage().window().maximize();
      
      try {
		  Thread.sleep(1000);
	  }catch (InterruptedException e) {
		  e.printStackTrace();
	  }
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
