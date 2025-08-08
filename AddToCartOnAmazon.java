package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;


public class AddToCartOnAmazon {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	  WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	  searchBox.sendKeys("GoPro HERO13");
	  searchBox.submit();
	  
	  // Scroll to the Results section
	  WebElement Results = driver.findElement(By.cssSelector(".a-size-base.a-color-secondary.a-text-normal"));
	  
	  JavascriptExecutor obj = (JavascriptExecutor) driver;
	  obj.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", Results);
	  
	  // Click on the First Result
	  List<WebElement> products = driver.findElements(By.cssSelector("div[role='listitem']"));
	  WebElement firstProduct = products.get(0); // Get the first one
	  
	  WebElement productLink = firstProduct.findElement(By.cssSelector(".a-link-normal.s-line-clamp-2.s-line-clamp-3-for-col-12.s-link-style.a-text-normal"));
	  productLink.click();
	  
	  
	  // Scroll to the Add to Cart section
	  WebElement addGiftOption = driver.findElement(By.xpath("//*[@id=\"a-autoid-0-announce\"]"));
	  obj.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", addGiftOption);
	  
	  // Click on the Add to Cart Button
	  WebElement addToCartButton = driver.findElement(By.id("add-to-cart-button"));	  
	  addToCartButton.click();
		  
	  // Pause to visually see the Result (Product Added to the Cart)
	  try {
	      Thread.sleep(2000);
	  } catch (InterruptedException e) {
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
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
