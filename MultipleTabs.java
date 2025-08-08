package com.example;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.util.List;
import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WindowType;


public class MultipleTabs {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	 
	  // Open first tab (main tab)
      driver.get("https://www.google.com");
      System.out.println("Opened Tab 1: Google");

      // Open second tab
      driver.switchTo().newWindow(WindowType.TAB);
      driver.get("https://www.wikipedia.org");
      System.out.println("Opened Tab 2: Wikipedia");

      // Open third tab
      driver.switchTo().newWindow(WindowType.TAB);
      driver.get("https://www.github.com");
      System.out.println("Opened Tab 3: GitHub");
      
      // Open fourth window (POP-UP style)
      driver.switchTo().newWindow(WindowType.WINDOW);
      driver.get("https://www.microsoft.com/en-in/");
      System.out.println("Opened Window 4: Microsoft (Pop-up style)");
      
      // Store window handles in a list
      List<String> allTabs = new ArrayList<>(driver.getWindowHandles());

      // Switch to last tab (Microsoft), then to previous (GitHub), then to first (Google)
      for (int i = allTabs.size() - 1; i >= 0; i--) {
          driver.switchTo().window(allTabs.get(i));
          System.out.println("Switched to tab: " + (i + 1));
          
         // Wait for visibility (demo purpose)
          try {
        	  	Thread.sleep(1000);
          }catch (InterruptedException e) {
        	  	e.printStackTrace();
          }
      }

      // Close tabs one by one from last to first
      for (int i = allTabs.size() - 1; i >= 0; i--) {
          driver.switchTo().window(allTabs.get(i));
          System.out.println("Closing tab: " + (i + 1));
          driver.close();
          
          // Wait for visibility (demo purpose)
          try {
        	  	Thread.sleep(1000);
          }catch (InterruptedException e) {
        	  	e.printStackTrace();
          }
      }

      System.out.println("All tabs closed.");
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
