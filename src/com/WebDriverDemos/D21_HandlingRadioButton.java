package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class D21_HandlingRadioButton {
	public static void main(String[]args)
	{
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		WebElement Rdbtn=driver.findElement(By.cssSelector("[value=\"f\"]"));
		System.out.println("is clicked" + Rdbtn.isSelected());
		Rdbtn.click();
		System.out.println("is clicked" + Rdbtn.isSelected());
		
	}

}
