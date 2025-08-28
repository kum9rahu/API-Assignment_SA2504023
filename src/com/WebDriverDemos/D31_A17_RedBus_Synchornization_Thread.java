package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D31_A17_RedBus_Synchornization_Thread {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		//From
		
	//	driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[1]/div[1]/div/div/div[1]")).click();
		driver.findElement(By.xpath("//div[text()='From']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("srcDest")).sendKeys("Kolh");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div/div[1]")).click();	

		//To
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[2]/div[2]/div[1]/div/i")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("srcDest")).sendKeys("Bang");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div/div/div")).click();

		//Calendar
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[3]")).click();
		Thread.sleep(1000);
		//date
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/div/div[1]/div[3]/div[3]/div[2]/div/ul/li[18]/div/div")).click();
		Thread.sleep(2000);

		//search
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div/div[2]/div/button")).click();
		Thread.sleep(2000);
		//display Result

		System.out.println(driver.findElement(By.xpath("//*[@id=\"38166581\"]/div[2]/div[3]/div/div[1]/div[1]")).getText());
	}

}
