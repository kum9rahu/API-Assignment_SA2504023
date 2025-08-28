package com.TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D07_TiraBeauty_Assignment {
	WebDriver driver;
	
  @Test(priority=1,groups="men")
  public void makeUpLnkclick() {
	  driver.findElement(By.linkText("Makeup")).click();
  }
  
  @Test(priority=2,groups="Women")
  public void skinLnkclick() {
	  driver.findElement(By.linkText("Skin")).click();
  }
  @Test(priority=3,groups="men")
  public void menLnkclick() {
	  driver.findElement(By.linkText("Men")).click();
  }
  @Test(priority=4,groups="Women")
  public void mom_BabyLnkclick() {
	  driver.findElement(By.linkText("Mom & Baby")).click();
  }
  
  @BeforeMethod(alwaysRun = true)
  public void beforeMethod() {
	  driver.get("https://www.tirabeauty.com/");
	  System.out.println("Title is :" +driver.getTitle());
  }

  @AfterMethod(alwaysRun = true)
  public void afterMethod() {
	  System.out.println("Current URL : " + driver.getCurrentUrl());
  }

  @BeforeTest(alwaysRun = true)
  public void beforeTest() {
	  driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  }

  @AfterTest(alwaysRun=true)
  public void afterTest() {
	  driver.close();
  }

}
