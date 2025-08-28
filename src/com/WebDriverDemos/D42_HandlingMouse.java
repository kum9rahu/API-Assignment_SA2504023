package com.WebDriverDemos;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class D42_HandlingMouse {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		driver.get("https://istqb.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Actions act= new Actions(driver);//Action class is needed for any Mouse action 
		
		WebElement splnk=driver.findElement(By.linkText("SPECIALIST"));
		
		act.moveToElement(splnk).perform();//will hover the mouse and perform 
		
		//use Menu Technique 
		List<WebElement> sbmnus= driver.findElements(By.xpath("//*[@id=\"sp-menu\"]/div/nav/ul/li[6]/div/div/ul/li"));
		
		System.out.println("Total Menus are :" + sbmnus.size());
		
		for(WebElement smnu : sbmnus)
		{
			System.out.println("Menus are :"+ smnu.getText());
		}
		
		//To click
		
		sbmnus.get(4).click();
	}

}
