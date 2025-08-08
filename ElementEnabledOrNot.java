package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ElementEnabledOrNot {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	 
      WebElement emailBox = driver.findElement(By.id("form-input-identity"));
      // emailBox.sendKeys("elon-musk@gmai.com");
	  
	  WebElement nextButton = driver.findElement(By.id("form-submit-continue"));
	  
	  System.out.println("Is the next button enabled : " + nextButton.isEnabled());
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://auth.tesla.com/en_in/oauth2/v1/authorize?redirect_uri=https%3A%2F%2Fwww.tesla.com%2Fteslaaccount%2Fowner-xp%2Fauth%2Fcallback&response_type=code&client_id=ownership&scope=offline_access%20openid%20ou_code%20email%20phone&audience=https%3A%2F%2Fownership.tesla.com%2F&locale=en-IN");
      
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
