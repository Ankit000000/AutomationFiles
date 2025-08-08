package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class GetTextOfElement {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	  WebElement banner = driver.findElement(By.xpath("//*[@id=\"post-128943\"]/div/div[1]/div/div[1]/div/div/div/div[1]/div[1]/div/div/p"));
	  
	  System.out.println("Text in the Banner is : " + banner.getText());
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://www.nasa.gov/");
      
      driver.manage().window().maximize();
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
