package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class D17_A11_LocatebyRelativeLocator {

	public static void main(String[] args) throws Exception {
	WebDriver driver =new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	//user-id
	
	driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.name("pass"))).sendKeys("text@123");
	//password
   driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.id("email"))).sendKeys("Pass123");
	//Login
	driver.findElement(RelativeLocator.with(By.tagName("button")).below(By.name("pass"))).click();
	//driver.close();
	
	/*driver.get("https://www.google.com/");
	driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(By.linkText("About"))).click();
	*/}

}
