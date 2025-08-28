package com.TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
//will execute the test case in alphabetic order as Priority is not mentioned 
public class D02_OnlineShopping {
	@Test
	public void testMacroan() {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://maccaron.in/en/");
		System.out.println("Title of webSite : " + driver.getTitle());
		driver.close();
	}
	@Test
	public void tirabeauty() {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.tirabeauty.com/");
		System.out.println("Title of webSite : " + driver.getTitle());
		driver.close();
	}

	@Test
	public void skinbae() {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("//https://www.skinbae.in//");
		System.out.println("Title of webSite : " + driver.getTitle());
		driver.close();
	}

	@Test
	public void nykaa() {
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.nykaa.com/");
		System.out.println("Title of webSite : " + driver.getTitle());
		driver.close();
	}
}
