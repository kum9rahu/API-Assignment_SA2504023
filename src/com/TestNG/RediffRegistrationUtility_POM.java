package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RediffRegistrationUtility_POM {
	//write the logic for all your operations
	//M1-Create one method and write all logic in one place
	//M2-Write all logic/Steps in separate methods-most Popular
	protected static WebDriver driver;
	public void setfname(String fn)
	{
		driver.findElement(By.xpath("//div[label='Full Name']/input[1]")).sendKeys(fn);
	}
	public void setmailid(String mail)
	{
		driver.findElement(By.cssSelector("[id^='login']")).sendKeys(mail);
	}
	public void setpass(String pass)
	{
		driver.findElement(By.cssSelector("[name^='pass']")).sendKeys(pass);
	}
	public void setcnfpass(String cpass)
	{
		driver.findElement(By.xpath("//*[@id=\"newpasswd1\"]")).sendKeys(cpass);
	}
	public void setdob(String day,String Month,String Year)
	{
		new Select(driver.findElement(By.xpath("//label[text()=\"Date of Birth\"]/following::select[1]"))).selectByContainsVisibleText(day);
		new Select(driver.findElement(By.xpath("//label[text()=\"Date of Birth\"]/following::select[2]"))).selectByContainsVisibleText(Month);
		new Select(driver.findElement(By.xpath("//label[text()=\"Date of Birth\"]/following::select[3]"))).selectByContainsVisibleText(Year);
	}
}
