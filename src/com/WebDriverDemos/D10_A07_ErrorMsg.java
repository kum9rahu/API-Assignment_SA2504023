package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class D10_A07_ErrorMsg {

	public static void main(String[] args) {

		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement userid= driver.findElement(By.id("email"));
		userid.sendKeys("test@gmail.com");
		WebElement passwd=driver.findElement(By.id("pass"));
		passwd.sendKeys("ABC@123");
		passwd.sendKeys(Keys.ENTER);//to press enter 
		WebElement errorMsg=driver.findElement(By.className("_9ay7"));
		String Msg =errorMsg.getText();//toget the message from control
		System.out.println(Msg);
		//System.out.println("Login Failure:"+errorMsg.getText());
		
		driver.close();
	}

}
