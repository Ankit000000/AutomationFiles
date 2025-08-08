package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LocatingMultiplesByTagName {
	WebDriver driver;
	
  @Test
  public void byIdLocatorExample() {
	  List<WebElement> links = driver.findElements(By.tagName("a"));
	  
	  System.out.println("Number of Links Found : " + links.size());
	  
	  links.stream()
	  .filter(element -> element.getText().length() > 0)
	  .forEach(element -> System.out.println(element.getText()));
	  
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://www.amazon.in/");
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
