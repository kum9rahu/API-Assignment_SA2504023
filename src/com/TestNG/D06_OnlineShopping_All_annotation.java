package com.TestNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class D06_OnlineShopping_All_annotation {

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Before-Method");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("Title of webSite : " + driver.getTitle());
	}

	WebDriver driver;
	@BeforeTest
	public void launching_Browser()
	{
		System.out.println("Before Test -Launch the browser");
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterTest
	public void Closing_Browser()
	{
		driver.close();
		System.out.println("After Test-close the browser");
	}
	@Test(priority=4)
	public void testMacroan() {
		driver.get("https://maccaron.in/en/");
	}

	@Test(priority=3)
	public void tirabeauty() {
		driver.get("https://www.tirabeauty.com/");
	}

	@Test(priority=2)
	public void skinbae() throws InterruptedException 
	{
		driver.get("//https://www.skinbae.in//");
	}

	@Test(priority=1)
	public void nykaa() {
		driver.get("https://www.nykaa.com/");

	}

}
