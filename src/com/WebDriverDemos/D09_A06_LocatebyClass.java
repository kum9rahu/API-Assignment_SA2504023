package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D09_A06_LocatebyClass {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(" https://www.google.com");
		WebElement searchbx=driver.findElement(By.className("gLFyf"));
		searchbx.sendKeys("Pattankodoli Yatra");
		searchbx.sendKeys(Keys.ENTER);

	}

}
