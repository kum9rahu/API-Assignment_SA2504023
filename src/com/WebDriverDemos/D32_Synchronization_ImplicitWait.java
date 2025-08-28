package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D32_Synchronization_ImplicitWait {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");
		//From
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[1]/div[1]/div/div/div[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("srcDest")).sendKeys("Kolh");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div/div[1]")).click();	
		Thread.sleep(2000);
		//To
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[2]/div[2]/div[1]/div/i")).click();
		
		driver.findElement(By.xpath("//*[@id=\"srcDest\"]")).sendKeys("Bang");
		//driver.findElement(By.id("srcDest")).sendKeys("Bang");
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div/div/div")).click();
		Thread.sleep(2000);
		//Calendar
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[3]")).click();
		
		//date
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[3]/div[3]/div[2]/div/ul/li[18]/div/div")).click();
		
		Thread.sleep(2000);
		//search
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/button")).click();
		Thread.sleep(2000);
		
		//display Result

		
		System.out.println(driver.findElement(By.xpath("//*[@id=\"38166581\"]/div[2]/div[3]/div/div[1]/div[1]")).getText());
	//System.out.println(driver.findElement(By.xpath("//*[@id=\"38166581\"]/div[2]/div[3]/div")).getText());
	}

}
