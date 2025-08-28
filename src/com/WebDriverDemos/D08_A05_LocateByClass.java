package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D08_A05_LocateByClass {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		//WebElement usernm=driver.findElement(By.className("inputtext _55r1 _6luy"));//each space contains seperate class
		//WebElement usernm=driver.findElement(By.name("email"));
		WebElement usernm=driver.findElement(By.className("_55r1"));
		usernm.sendKeys("rahulcoolmanit@gmail.com");
		//WebElement userpwd=driver.findElement(By.className("inputtext _55r1 _6luy _9npi"));
		//WebElement userpwd=driver.findElement(By.name("pass"));
		WebElement userpwd=driver.findElement(By.className("_9npi"));
		userpwd.sendKeys("home@0510");
		//WebElement loginbtn=driver.findElement(By.className("_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy"));
		WebElement loginbtn=driver.findElement(By.className("_51sy"));
		//WebElement loginbtn=driver.findElement(By.name("login"));
		loginbtn.click();
		

	}

}
