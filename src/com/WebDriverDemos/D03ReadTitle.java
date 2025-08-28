package com.WebDriverDemos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D03ReadTitle {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/downloads/");
		String title =driver.getTitle();//Read the title 
		System.out.println("Title: " + title);
		if(title.contains("Selenium")) {
			System.out.println("Test case:Passed");
		}
		else
		{
			System.out.println("Test case:Failed");
		}
		driver.close();

	}
}
