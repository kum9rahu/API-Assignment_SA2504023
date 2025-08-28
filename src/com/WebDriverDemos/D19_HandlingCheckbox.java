package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D19_HandlingCheckbox {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,300)", "");
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));

		WebElement chkbx=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type=\"checkbox\"]")));
		System.out.println("Before check box selected: "+chkbx.isSelected());
		System.out.println("Before isEnabled: "+chkbx.isEnabled());
		System.out.println("Before isDisplayed: "+chkbx.isDisplayed());
		
		if(chkbx.isSelected()== false) {
			chkbx.click();
			
		}
		System.out.println("After check box selected: "+chkbx.isSelected());
		System.out.println("After isEnabled: "+chkbx.isEnabled());
		System.out.println("After isDisplayed: "+chkbx.isDisplayed());

	}

}
