package com.WebDriverDemos;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class D41_HandlingMenus {

	public static void main(String[] args) {
		WebDriver driver= new EdgeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).submit();
		//Trick
		//To handle the Menu -1. select any Menu ->Right Click->inspect->then Highlighted Tag->copy xpath option
		
		//Pick xpath of any menu like below 
		
		//*[@id="app"]/div[1]/div[1]/aside/nav/div[2]/ul/li[7]/a/span
		
		//and remove indexes from behind so that you can have list of menu
		
		//*[@id="app"]/div[1]/div[1]/aside/nav/div[2]/ul/li
		
		List<WebElement>menulst=driver.findElements(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li"));
		
		System.out.println("Total Menus are :" + menulst.size());
		
		//To see the Menu
		for(WebElement mlst : menulst)
		{
		System.out.println("Menus are :"+mlst.getText());
		}
		
		//To click on specific Menu ex:Leave at 2 (starts with 0)
		menulst.get(2).click();
	}

}
