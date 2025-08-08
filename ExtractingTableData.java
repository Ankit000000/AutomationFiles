package com.example;

import org.testng.annotations.Test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;


public class ExtractingTableData {
	WebDriver driver;
	
  @Test
  public void mainTestingFunction() {
	  
	  // -------------------------------------------------------------------------------------------------------------------------

	  WebElement studentsTable = driver.findElement(By.id("ex1"));
	  
	  JavascriptExecutor obj = (JavascriptExecutor) driver;
	  obj.executeScript("arguments[0].scrollIntoView({behavior: 'auto'})", studentsTable);
	  
	  try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
	  
	  // Putting all the table elements in a List
	  List<WebElement> tableElements = driver.findElements(By.xpath("//*[@id=\"ex1\"]/div/table/tbody/tr/td"));
	  
	  List<String> tableElementsText = new ArrayList<>();
	  
	  System.out.println("Number of Elements found in table are : " + tableElements.size());
	  
	  // Putting all the WebElements into a List in the form of an String
	  if(tableElements.size() > 0) {
		  for( WebElement element : tableElements) {
			  tableElementsText.add(element.getText());
		  }
	  }
	  
	  // Creating a map to put First Name and Favorite Number table elements
	  HashMap<String, Double> map = new HashMap<>();
	  
	  // Put the First Name and Favorite Number table elements into a Map
	  for(int i=0; i<tableElementsText.size(); i=i+5) {
		  map.put(tableElementsText.get(i), Double.parseDouble(tableElementsText.get(i+4)));
	  }
	  
	  // Printing the elements of a Map
	  for(Map.Entry<String, Double> entry: map.entrySet()) {
		  System.out.println("Key : " + entry.getKey() + " and Value : " + entry.getValue());
	  }
	  
	  // -------------------------------------------------------------------------------------------------------------------------
	  
	  String minKey = null;
	  double minValue = Double.MAX_VALUE;

	  // Finding the Key with the minimum value
	  for (Map.Entry<String, Double> entry : map.entrySet()) {
	      if (entry.getValue() < minValue) {
	          minValue = entry.getValue();
	          minKey = entry.getKey();
	      }
	  }

	  System.out.println("The \"First Name\" with the minimum \"Favorite Number\" (" + minValue + ") is " + minKey + "\n");
	  
	  // -------------------------------------------------------------------------------------------------------------------------

  }
  
  @BeforeMethod
  public void beforeMethod() {
	  System.setProperty("webdriver.chrome.driver",
              "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
      driver = new ChromeDriver();
      driver.get("https://www.w3.org/WAI/ARIA/apg/patterns/table/examples/sortable-table/");
      
      driver.manage().window().maximize();
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
