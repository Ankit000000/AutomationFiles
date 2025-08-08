package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class MouseHover {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	  
	  try {
		  Thread.sleep(1000);
	  }catch (InterruptedException e) {
		  e.printStackTrace();
	  }
	  
	  WebElement primeLink = driver.findElement(By.linkText("Prime"));
	  
	  Actions action = new Actions(driver);
	  action.moveToElement(primeLink).perform();
	  
//	  WebElement joinPrimeNowButton = driver.findElement(By.xpath("//*[@id=\"pin-flyout-cta-button\"]/span/a"));
//	  action.moveToElement(joinPrimeNowButton).click();
	  
	  try {
		  Thread.sleep(3000);
	  }catch (InterruptedException e) {
		  e.printStackTrace();
	  }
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
