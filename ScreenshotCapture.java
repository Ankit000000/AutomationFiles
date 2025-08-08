package com.example;

import org.testng.annotations.Test;

import com.google.common.io.Files;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;


public class ScreenshotCapture {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	 
	  // Cast driver to Take a Screenshot
      TakesScreenshot screenshot = (TakesScreenshot) driver;

      // Capture screenshot and store it in a temporary file
      File src = screenshot.getScreenshotAs(OutputType.FILE);

      // Define destination file path
      File dest = new File("./src/test/java/src/test/resources/drivers/Amazon_homepage.png");

      try {
          // Copy the file to the destination
          Files.copy(src, dest);
          System.out.println("Screenshot saved successfully at: " + dest.getAbsolutePath());
      } catch (IOException e) {
          System.out.println("Failed to save screenshot: " + e.getMessage());
      }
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
