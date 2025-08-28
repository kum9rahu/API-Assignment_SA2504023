package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class D44_Drag_Drop_Action {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.linkText("Droppable")).click();
		
		Actions act=new Actions(driver);
		
		////since there is only one Frame 
		//	driver.switchTo().frame(0);
		//if we are not sure about frame indexes then Take a xpath of any locator of frame
		driver.switchTo().frame(driver.findElement(By.xpath("//*[@id=\"content\"]/iframe")));
		
		//Drag and Drop means - it will drag from source and drop to Target element
		WebElement source=driver.findElement(By.id("draggable"));
		
		WebElement target=driver.findElement(By.id("droppable"));
		
		//dragAndDrop- will drag from source and drop to Target 
		act.dragAndDrop(source, target).perform();
		
		//why we have used switchTo.frame because without this it was not working  as we are getting  NoSuchElementException -
		//Reason for above messages are 
		//1. id is correct and Locator is  not dynamic
		//2.No synchronization issue as we are handling Implicitly wait 
		//3. Locator value is wrong 
		//but all is correct but still we are getting -
		
		//Reason is current locator is inside the Frame ->which selenium is not chekcing inside the frame  
		
	}

}
