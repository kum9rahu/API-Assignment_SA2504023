package com.TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D04_Before_After_Test {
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
		System.out.println("Title of webSite : " + driver.getTitle());
	}

	@Test(priority=3)
	public void tirabeauty() {
		driver.get("https://www.tirabeauty.com/");
		System.out.println("Title of webSite : " + driver.getTitle());
	}

	@Test(priority=2)
	public void skinbae() throws InterruptedException 
	{
		driver.get("//https://www.skinbae.in//");
		System.out.println("Title of webSite : " + driver.getTitle());
	}

	@Test(priority=1)
	public void nykaa() {
		driver.get("https://www.nykaa.com/");
		System.out.println("Title of webSite : " + driver.getTitle());

	}
}
