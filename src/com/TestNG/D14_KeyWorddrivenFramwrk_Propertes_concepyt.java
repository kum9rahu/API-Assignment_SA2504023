package com.TestNG;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D14_KeyWorddrivenFramwrk_Propertes_concepyt {
	WebDriver driver;
//Here i want to read the data from the property file to do this -need to create below objects
	File f1;            //to handle any kind of file 
	FileInputStream fis; //to handle Read operation -File Imput Stream
	Properties prop;      //this file contains Properties -so need to get one more object 
  @Test
  public void testAutomation() {
	  driver.findElement(By.id(prop.getProperty("nametbXID"))).sendKeys("Rahul Kumar");
	  driver.findElement(By.cssSelector(prop.getProperty("EmailCSS"))).sendKeys("kum9.rahul@gmail.com");
	  driver.findElement(By.xpath(prop.getProperty("Phxpath"))).sendKeys("998877662");
	  driver.findElement(By.xpath(prop.getProperty("AddRlpth"))).sendKeys("Amanora Park Town ");
  }
  @BeforeTest
  //need to configuration -one time before reading 
  public void beforeTest() throws IOException {
	//1. configure file and pass of the path (to get the path Right click -copy qualified path and remove extra before src 
	//  file=new File("/MySelenium_Automation_Project/src/com/TestNG/TestAutomationLocators.properties") ;
	f1=new File("src/com/TestNG/TestAutomationLocators.properties") ;
	//2. Read the from the file 
	fis =new FileInputStream(f1);
	//3.configure property object as well
	prop= new Properties();
	//4. load all the properties from .properties file in prop object  
	prop.load(fis);
	
	
	//to get the value from the properties
	System.out.println(prop.getProperty("url"));

	driver = new EdgeDriver();
	driver.get(prop.getProperty("url"));
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,200)", " ");
  }

  @AfterTest
  public void afterTest() {
	  
  }

}
