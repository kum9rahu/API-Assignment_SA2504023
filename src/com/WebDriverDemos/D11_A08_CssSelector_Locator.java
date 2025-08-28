package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D11_A08_CssSelector_Locator {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		WebElement fullName=driver.findElement(By.cssSelector("input[placeholder=\"Enter your full name\"]"));
		fullName.sendKeys("Rahul Kumar");//Name
		WebElement Redifid=driver.findElement(By.cssSelector("input[name^=login][placeholder=\"Enter Rediffmail ID\"]"));
		Redifid.sendKeys("kum9.rahul");//id
		WebElement avail=driver.findElement(By.cssSelector("input[value$=availability]"));
		avail.click();//check-available id
		
	}

}
