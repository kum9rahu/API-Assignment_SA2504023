package com.TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class D13_ParameterizationthrXML {
	WebDriver driver;
@Parameters({"userName","userPassword"})
  @Test
  public void login(String uid,String upswd) {
	  driver.findElement(By.id("username")).sendKeys(uid);
	  driver.findElement(By.id("password")).sendKeys(upswd);
	  driver.findElement(By.id("submit")).click();
  }
  @AfterMethod
  public void logout(){
	  driver.findElement(By.linkText("Log out")).click();
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new EdgeDriver();
	  driver.get("https://practicetestautomation.com/practice-test-login/");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  }

  @AfterTest
  public void afterTest() {
	  driver.close();
	 
  }

}
