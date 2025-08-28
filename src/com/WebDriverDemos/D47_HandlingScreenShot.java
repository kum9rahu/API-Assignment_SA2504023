package com.WebDriverDemos;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D47_HandlingScreenShot {

	public static void main(String[] args) throws InterruptedException, IOException  {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoqa.com/automation-practice-form");
		driver.findElement(By.id("firstName")).sendKeys("Rahul");
		driver.findElement(By.id("lastName")).sendKeys("Kumar");
		driver.findElement(By.id("userEmail")).sendKeys("kum8.rahul@gmail.com");

		JavascriptExecutor js=(JavascriptExecutor) driver;

		// Wait for options to be visible
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

		//Gender
		js.executeScript("arguments[0].click()", driver.findElement(By.id("gender-radio-1")));

		//Mobile
		driver.findElement(By.cssSelector("[id=userNumber]")).sendKeys("9987658812");

		//Date of Birth 
		driver.findElement(By.id("dateOfBirthInput")).sendKeys(Keys.CONTROL + "A");
		WebElement DOB=driver.findElement(By.id("dateOfBirthInput"));
		DOB.sendKeys("09 Dec 1986");
		DOB.sendKeys(Keys.ENTER);


		js.executeScript("window.scrollBy(0,500)", " ");
		//Subject 
		WebElement subject=driver.findElement(By.id("subjectsInput"));
		subject.sendKeys("P");
		subject.sendKeys(Keys.ENTER);
		subject.sendKeys("H");
		subject.sendKeys(Keys.ENTER);
		//driver.findElement(By.xpath("//*[@id=\"react-select-2-option-0\"]")).click();

		//Hobbies -Reading
		// Overlapping elements
		js.executeScript("arguments[0].click()", driver.findElement(By.id("hobbies-checkbox-2")));

		//Picture 
		driver.findElement(By.id("uploadPicture")).sendKeys("C:\\Users\\kum9r\\Downloads\\swaroop drawing.png");

		//Address

		driver.findElement(By.id("currentAddress")).sendKeys("Amanora-Park Town , Adreno Tower 38 -Hadapsar -411028");

		js.executeScript("window.scrollBy(0,200)", " ");

		//State 
		Thread.sleep(5000);

		WebElement state= driver.findElement(By.id("react-select-3-input"));
		state.sendKeys("Haryana");
		state.sendKeys(Keys.ENTER);

		//City
		WebElement City=driver.findElement(By.id("react-select-4-input"));
		City.sendKeys("Panipat");
		City.sendKeys(Keys.ENTER);
		
		//Submit 
		Thread.sleep(5000);
		driver.findElement(By.id("submit")).submit();
		
		
		//ScreenShot -Logic 
		// store the screenshot inside the file -and file extension should be jpeg
		//1st we need to take screenshot and store inside the file -
		//step1 -create object of File ex:Screenshot
		//step2 : two bracket-TakesScreenshot is an interface and convert in to driver and we have to call a method getScreenshotAs
		//this will take screen shot and this will stored in Screensht Object -this object is not a physical file -no then we need 
		//to handle this -covert this object in a file using FileHandler
		//copy Method will copy the screenshot and will create new file and give the name of file.
		//
		//if you dont give the path -it will place the screen print where the project is created by default  
		File Screensht =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(Screensht, new File("D:\\Automation Testing\\Selenium\\ScreenShots\\Registration.jpeg"));
		
		System.out.println("ScreenShot Captured ");

	}

}
