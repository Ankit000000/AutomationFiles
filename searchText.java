package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import org.testng.Assert;

public class searchText {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		System.setProperty("webdriver.chrome.driver",
                "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	}
	
  @Test
  public void searchProduct() {
	  WebElement searchBox = driver.findElement(By.name("keyword"));
      searchBox.sendKeys("Bulldog");
      
      WebElement searchButton = 
              driver.findElement(By.name("searchProducts"));
      searchButton.click();
      Assert.assertEquals(driver.getTitle(), "Friendly dog from England");
  }
  
  @AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
