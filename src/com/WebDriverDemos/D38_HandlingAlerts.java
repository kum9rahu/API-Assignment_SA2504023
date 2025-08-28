package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D38_HandlingAlerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/alerts");

		//To click Alert window we need to scroll -javascript executor needed
		JavascriptExecutor js=(JavascriptExecutor)driver;

		js.executeScript("window.scrollBy(0,500)", " ");

		driver.findElement(By.id("alertButton")).click();

		Alert alt;

		alt = driver.switchTo().alert();//driver.switchTo().alert()-->it  will switch to alert window

		System.out.println(alt.getText());//will get the text on alert 
		Thread.sleep(5000);
		alt.accept();//will click on Ok button
		//alt.

		//Alert with Timer
		driver.findElement(By.id("timerAlertButton")).click();

		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());

		alt=driver.switchTo().alert();

		Thread.sleep(2000);

		alt.accept();

		//Alert with Confirm-//ok or Cancel
		WebElement ConfirmBtn=driver.findElement(By.id("confirmButton"));

		js.executeScript("arguments[0].click()", ConfirmBtn);
		alt=driver.switchTo().alert();
		System.out.println(alt.getText());

		alt.dismiss();

		System.out.println(driver.findElement(By.id("confirmResult")).getText());

		//Alert with Input
	
		WebElement Prmptbtn=driver.findElement(By.id("promtButton"));
		

		js.executeScript("arguments[0].click()", Prmptbtn);
		
		alt=driver.switchTo().alert();

		//System.out.println(alt.getText());

		alt.sendKeys("Rahul");

		alt.accept();

		System.out.println(driver.findElement(By.id("promptResult")).getText());
		//driver.close();



	}

}
