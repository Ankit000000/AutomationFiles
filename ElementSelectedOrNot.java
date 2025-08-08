package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;


public class ElementSelectedOrNot {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	  
	  WebElement studentRegistrationForm = driver.findElement(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/h5"));
	  
	  JavascriptExecutor obj = (JavascriptExecutor) driver;
	  obj.executeScript("arguments[0].scrollIntoView({behavior: 'smooth'})", studentRegistrationForm);
	  
	  try {
	      Thread.sleep(2000);
	  } catch (InterruptedException e) {
	      e.printStackTrace();
	  }	  	  

	  WebElement sportsCheckboxDiv = driver.findElement(By.xpath("//*[@id=\"hobbiesWrapper\"]/div[2]/div[1]"));
	  sportsCheckboxDiv.click();
	  
	  try {
	      Thread.sleep(2000);
	  } catch (InterruptedException e) {
	      e.printStackTrace();
	  }
	  
	  WebElement sportsCheckboxInput = driver.findElement(By.id("hobbies-checkbox-1"));

	  System.out.println("Is the next button enabled : " + sportsCheckboxInput.isSelected());
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://demoqa.com/automation-practice-form");
      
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
