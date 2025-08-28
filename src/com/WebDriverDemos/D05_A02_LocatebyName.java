package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D05_A02_LocatebyName {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		WebElement userName=driver.findElement(By.name("txtCustomerID"));
		userName.sendKeys("Kum9.rahul");
		WebElement userPass=driver.findElement(By.name("txtPassword"));
		userPass.sendKeys("test123");
		WebElement loginbtn=driver.findElement(By.name("Butsub"));
		loginbtn.click();

	}

}
