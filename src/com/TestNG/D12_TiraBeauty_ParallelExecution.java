package com.TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D12_TiraBeauty_ParallelExecution {
	WebDriver driver;
	@Test(priority=1)
	public void MakeUpClick () {
		driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.tirabeauty.com/");
		System.out.println("Title is :" + driver.getTitle()); 
		driver.findElement(By.linkText("Makeup")).click();
		System.out.println("Current URL IS:"+ driver.getCurrentUrl());
		driver.close();
	}
	@Test(priority=2)
	public void SkinClick () {
		driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.tirabeauty.com/");
		System.out.println("Title is :" + driver.getTitle()); 
		driver.findElement(By.linkText("Skin")).click();
		System.out.println("Current URL IS:"+ driver.getCurrentUrl());
		driver.close();
	}
	@Test(priority=3)
	public void MenClick () {
		driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.tirabeauty.com/");
		System.out.println("Title is :" + driver.getTitle()); 
		driver.findElement(By.linkText("Men")).click();
		System.out.println("Current URL IS:"+ driver.getCurrentUrl());
		driver.close();
	}
	@Test(priority=4)
	public void Mom_Baby_Click () {
		driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.tirabeauty.com/");
		System.out.println("Title is :" + driver.getTitle()); 
		driver.findElement(By.linkText("Mom & Baby")).click();
		System.out.println("Current URL IS:"+ driver.getCurrentUrl());
		driver.close();
	}
	@BeforeMethod
	public void beforeMethod() {


	}

	@AfterMethod
	public void afterMethod() {
		
	}

	@BeforeTest
	public void beforeTest() {

	}

	@AfterTest
	public void afterTest() throws InterruptedException {
	}

}
