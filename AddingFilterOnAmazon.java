package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AddingFilterOnAmazon {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	  
	  String brandName = new String();

	  WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	  searchBox.sendKeys("Android phones");
	  searchBox.submit();
	  
	  WebElement textOfBrand = driver.findElement(By.xpath("//*[@id='filter-p_123']/span/span[1]/li/span/a/span"));
	  brandName = textOfBrand.getText();
	
	  WebElement brandFilter = driver.findElement(By.xpath("//*[@id='filter-p_123']/span/span[1]/li/span/a"));
	  brandFilter.click();
	  
	  try {
		  Thread.sleep(1000);
	  }catch (InterruptedException e) {
		  e.printStackTrace();
	  }

	  // List of all the filtered products which contains the brand name
	  List<WebElement> samsungBrandsList = driver.findElements(By.xpath("//*/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2/span"));
	  
	  boolean allContainBrandName = true;

	  for (WebElement brand : samsungBrandsList) {
	      String text = brand.getText();
	      // System.out.println(text);

	      if (!text.toLowerCase().contains(brandName.toLowerCase())) {  // Case-insensitive check
	    	  allContainBrandName = false;
	          break; // No need to check further if one fails
	      }
	  }
	  
	  if (allContainBrandName) {
	      System.out.println("Success: All the Filtered Products contains the brand name " + brandName);
	  } else {
	      System.out.println("Failure: Not all the Filtered Products contains the brand name " + brandName);
	  }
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
