package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D06_A03_LocatebyID {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		WebElement userid=driver.findElement(By.id("txtCustomerID"));
		userid.sendKeys("Swarn@774");
		WebElement Pass=driver.findElement(By.id("txtPassword"));
		Pass.sendKeys("Sona123");
		WebElement loginbtn=driver.findElement(By.id("Butsub"));
		loginbtn.click();

	}

}
