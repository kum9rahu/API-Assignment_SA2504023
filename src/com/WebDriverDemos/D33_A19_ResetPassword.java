package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D33_A19_ResetPassword {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://dash.bling-center.com/platform/signIn.html");
		
		driver.findElement(By.className("forget-password-btn")).click();
		
		driver.findElement(By.id("email1")).sendKeys("kum9.rahul@yahoo.com");
		
		//driver.findElement(By.className("reset-pwd signIn-btn")).click();
		
		driver.findElement(By.xpath("//*[@id=\"main-container\"]/div/div[1]/div/div[2]/button[2]")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.id("resetsuccess")).getText());
		//driver.close();
	
	}

}
