package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class GetAttributesOfElement {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	  WebElement searchBox = driver.findElement(By.cssSelector(".nav-search-field input#twotabsearchtextbox"));
	  
	  System.out.println("name of the search box is : " + searchBox.getAttribute("name"));
	  System.out.println("placeholder of the search box is : " + searchBox.getAttribute("placeholder"));
	  System.out.println("aria-label of the search box is : " + searchBox.getAttribute("aria-label"));
	  System.out.println("class of the search box is : " + searchBox.getAttribute("class"));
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
