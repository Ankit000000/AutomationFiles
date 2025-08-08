package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class TooltipVerification {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	 
	  WebElement russianLink = driver.findElement(By.id("js-link-box-ru"));
	  
	  String tooltip = russianLink.getAttribute("title");
	  
	  System.out.println("The Tooltip text is : " + tooltip);
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://www.wikipedia.org/");
      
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
