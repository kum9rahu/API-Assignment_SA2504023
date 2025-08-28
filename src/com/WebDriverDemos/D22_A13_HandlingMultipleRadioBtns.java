package com.WebDriverDemos;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class D22_A13_HandlingMultipleRadioBtns {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://echoecho.com/htmlforms10.htm");
		List <WebElement>btnlst = driver.findElements(By.cssSelector("[name^=group]"));
		
		for(WebElement bn:btnlst)
		{
			System.out.println("is clicked "+bn.isSelected());
			bn.click();
			System.out.println("is clicked "+bn.isSelected());
		}
		
	}

}
