package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class D39_HandlingFileUpload {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoqa.com/automation-practice-form");
		driver.findElement(By.id("firstName")).sendKeys("Rahul");
		driver.findElement(By.id("lastName")).sendKeys("Kumar");
		driver.findElement(By.id("userEmail")).sendKeys("kum8.rahul@gmail.com");

		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//*[@id=\"genterWrapper\"]/div[2]/div[1]/label")).click();
		JavascriptExecutor js=(JavascriptExecutor) driver;

		js.executeScript("arguments[0].click", driver.findElement(By.id("gender-radio-1")));

		driver.findElement(By.cssSelector("[id=userNumber]")).sendKeys("9987658812");
		driver.findElement(By.id("dateOfBirthInput")).sendKeys(Keys.CONTROL + "A");
		WebElement DOB=driver.findElement(By.id("dateOfBirthInput"));
		DOB.sendKeys("09 Dec 1986");
		DOB.sendKeys(Keys.ENTER);

		Thread.sleep(5000);

		//Subject 
		js.executeScript("window.scrollBy(0,300)", " ");

		driver.findElement(By.id("subjectsInput")).sendKeys("QA");

		//Hobbies -Reading
		//This method is typically used to bypass click issues like:

		//	1. ElementClickInterceptedException

		//	2. Hidden elements

		//3. Overlapping elements
		js.executeScript("arguments[0].click()", driver.findElement(By.id("hobbies-checkbox-2")));

		//file Upload
		//during upload inspect -if you notice 
		//1. during inspect if type is file then directly use id and sendkeys to provide path 
		//2. shift + right click ->copy as path -->to select the path 
		//3. give the path without double quotes 
		//4. replace single \ with double \\

		//Picture 
		driver.findElement(By.id("uploadPicture")).sendKeys("C:\\Users\\kum9r\\Downloads\\swaroop drawing.png");

		//Address

		driver.findElement(By.id("currentAddress")).sendKeys("Amanora-Park Town , Adreno Tower 38 -Hadapsar -411028");

		//State and City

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

		//for removing the google adv

		((JavascriptExecutor) driver).executeScript("document.getElementById('fixedban').remove()");

		WebElement successchk=driver.findElement(By.id("example-modal-sizes-title-lg"));
		if(successchk.getText().contains("Thanks"))
		{
			System.out.println("Registration done successfully Message : "+successchk.getText());
			//close the Registration form 
			driver.findElement(By.id("closeLargeModal")).click();
		}
		else
		{
			System.out.println("Registration Failed");
		}

	}

}
