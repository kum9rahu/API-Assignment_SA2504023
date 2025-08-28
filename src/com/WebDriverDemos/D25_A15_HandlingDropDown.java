package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class D25_A15_HandlingDropDown {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebElement drplst= driver.findElement(By.cssSelector("[name=\"SiteMap\"]"));
		Select docnbr=new Select(drplst);
		docnbr.selectByVisibleText("doc 2");
		System.out.println("Selected document is :" +docnbr.getFirstSelectedOption().getText());

	}

}
