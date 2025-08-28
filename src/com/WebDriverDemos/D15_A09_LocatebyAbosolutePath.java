package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class D15_A09_LocatebyAbosolutePath {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[2]/input")).sendKeys("Rahul Kumar");
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("kum9.rahulwa");;
		driver.findElement(By.xpath("html/body/div/div[2]/form/div/div[4]/input")).click();
		driver.findElement(By.xpath("html/body/div/div[2]/form/div/div[6]/div/input")).sendKeys("test123");
		driver.findElement(By.xpath("html/body/div/div[2]/form/div/div[7]/div/input")).sendKeys("test123");
		
	}

}
