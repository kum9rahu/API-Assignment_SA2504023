package com.WebDriverDemos;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class D43_RightClick_DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions act=new Actions(driver);
		
		//here if we do right click for inspect -it does not allow to inspect and it starts taking atcion menus
		//so to get xpath -do Fn+F12 -and inspect by hovering the inspect icon
		
		WebElement Rgtclkbtn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		
		//for Right Click action-use contextClick() method and then Perform()
		
		//Method-1
		//act.moveToElement(Rgtclkbtn).contextClick().perform();
		
		//Methhod -2
		act.contextClick(Rgtclkbtn).perform();
		
		//suppose if we want to see the menus after right click
		/*use Menu Technique -
		To handle the Menu -1. select any Menu ->Navigate >inspect in tag section -> Highlight the menu ->copy xpath option
		
		Pick xpath of any menu like below 
		
		//*[@id="authentication"]/ul/li[2]
		
		and remove indexes from behind a so that you can have list of menu
		
		//*[@id="authentication"]/ul/li
		
		*/
		List<WebElement> Rgtclkmnu=driver.findElements(By.xpath("//*[@id=\"authentication\"]/ul/li"));
		
		System.out.println("No of Menus visible after right clicks are :"+Rgtclkmnu.size());
		
		//show all Menu
		for(WebElement rtmnus:Rgtclkmnu)
		{
		System.out.println(rtmnus.getText());
		}
		
		//click on any Right click Menus
		Rgtclkmnu.get(3).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		
		Thread.sleep(5000);
		//Double click action
		//In this website when we do double click after right click action it is overlapping and right click menus are appearing on this
		//so we need to click some where before double click action 
		
		driver.findElement(By.id("authentication")).click();
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		
		WebElement Doubleclk= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"authentication\"]/button")));
			
		//for double Click action-use doubleClick() method and then Perform()
		act.doubleClick(Doubleclk).perform();
		
		Thread.sleep(5000);
		//to Handle alert
		
		System.out.println(driver.switchTo().alert().getText());
		
		driver.switchTo().alert().accept();
		
		driver.close();
	}

}
