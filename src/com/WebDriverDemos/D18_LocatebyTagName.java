package com.WebDriverDemos;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class D18_LocatebyTagName {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		List<WebElement> taglst= driver.findElements(By.tagName("a"));
		System.out.println("Total Links "+ taglst.size());
		System.out.println("First element: " + taglst.get(0).getText());
		//showing all the controls from the list 
		for(WebElement l:taglst) {
			System.out.println(l.getText());
		}
		driver.close();

	}

}
