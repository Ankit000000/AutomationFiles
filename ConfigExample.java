package com.example;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
 
import org.openqa.selenium.chrome.ChromeDriver;
 
public class ConfigExample {
	public void readConfigFile() throws IOException, InterruptedException {
		//To read the file
 
		FileReader reader = new FileReader ("config-properties");
		//create object of Properties class. This is in java
 
		Properties props = new Properties();
 
		//load the property file using properties object
 
		props.load(reader);
 
		System.setProperty("webdriver.chrome.driver", "./src/test/java/src/test/resources/drivers/chromedriver-win64/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//takes the key of the property as a parameter and returns the matched key from the 
		driver.get (props.getProperty ("URL"));
		Thread.sleep(2000); 
		driver.close();
	}
 
}