package com.TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class D03_OnlineShopping_Priority 
{
	//Test case will get executed based on the priority 
	@Test(priority=4)
	public void testMacroan() {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://maccaron.in/en/");
		System.out.println("Title of webSite : " + driver.getTitle());
		driver.close();
	}
	@Test(priority=3)
	public void tirabeauty() {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.tirabeauty.com/");
		System.out.println("Title of webSite : " + driver.getTitle());
		driver.close();
	}

	@Test(priority=2)
	public void skinbae() {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("//https://www.skinbae.in//");
		System.out.println("Title of webSite : " + driver.getTitle());
		driver.close();
	}

	@Test(priority=1)
	public void nykaa() {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.nykaa.com/");
		System.out.println("Title of webSite : " + driver.getTitle());
		driver.close();
	}
}