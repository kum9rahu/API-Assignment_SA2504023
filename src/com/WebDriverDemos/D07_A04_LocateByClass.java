package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D07_A04_LocateByClass {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		WebElement userId=driver.findElement(By.className("form-control"));
		userId.sendKeys("Swaroop@Maurya");
		WebElement passwd=driver.findElement(By.name("txtPassword"));
		passwd.sendKeys("test123");
		passwd.sendKeys(Keys.ENTER);

	}

}
