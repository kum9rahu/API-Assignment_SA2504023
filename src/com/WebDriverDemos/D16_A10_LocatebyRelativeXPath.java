package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D16_A10_LocatebyRelativeXPath {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		driver.findElement(By.xpath("//form[@method=\"post\"]/fieldset/div[2]/fieldset/input")).sendKeys("Kum9.rahul");
		driver.findElement(By.xpath("//input[@id=\"txtPassword\"]")).sendKeys("pass123");
		driver.findElement(By.xpath("//form[@method=\"post\"]/fieldset/div[3]/div/input")).click();
	}

}
