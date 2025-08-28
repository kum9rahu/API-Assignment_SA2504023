package com.WebDriverDemos;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class A16_AssignmentVrushali {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/automation-practice-form");

		driver.findElement(By.id("firstName")).sendKeys("Vrushali");
		driver.findElement(By.id("lastName")).sendKeys("Sawarkar");
		driver.findElement(By.id("userEmail")).sendKeys("vrushalisawarkar6@gmail.com");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)", "");
		driver.findElement(By.xpath("//label[@for=\"gender-radio-2\"]")).click();

		driver.findElement(By.id("userNumber")).sendKeys("8181818181");

		driver.findElement(By.id("dateOfBirthInput")).sendKeys(Keys.CONTROL+"A");
		driver.findElement(By.id("dateOfBirthInput")).sendKeys("06 Aug 1993");
		driver.findElement(By.id("dateOfBirthInput")).click();
		js.executeScript("window.scrollBy(0, 500)", "");
		
		driver.findElement(By.id("subjectsInput")).sendKeys("QA");
		//driver.findElement(By.xpath("//label[@for=\"hobbies-checkbox-1\"]")).click();
		//driver.findElement(By.id("currentAddress")).sendKeys("Faridabad,Haryana");

				}
			
		}

	




