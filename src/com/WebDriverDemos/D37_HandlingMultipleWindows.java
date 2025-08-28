package com.WebDriverDemos;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D37_HandlingMultipleWindows {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.naukri.com/");

		JavascriptExecutor js=(JavascriptExecutor)driver;

		js.executeScript("window.scrollBy(0,300)","");//will scroll the window vertically by 100 pixel

		//js.executeScript("window.scrollBy(100,0)","");//will scroll the window Horizontally by 100 pixel

		//If Xpath is keep changing ex: Supply chain path is chnaged after refesh but it is there some where in the span ..
		//then we use contains xpath 
		driver.findElement(By.xpath("//span[contains(text(),\"Remote\")]")).click();

		Set<String> windows= driver.getWindowHandles();//getWindowHandles()- will return the id of all windows by web driver and return type is set of strings

		System.out.println(windows);

		Iterator<String> itr=windows.iterator();//Iterator is an interface which is used to read/Iterate element one by one from collections especially set 

		String win1=itr.next();//will return the first element 

		String win2=itr.next();//will return the first element 

		System.out.println(win1);

		System.out.println(win2);

		driver.switchTo().window(win2);
		Thread.sleep(2000);
		System.out.println("Title"+ driver.getTitle());
		driver.findElement(By.xpath("//*[@id=\"search-result-container\"]/div[1]/div[1]/div/div/div[2]/div[1]/div[2]/div[1]/label/i")).click();
		driver.switchTo().window(win1);
		Thread.sleep(2000);
		System.out.println("Title"+ driver.getTitle());
		//driver.close();
		driver.quit();//will close all the windows by webdriver
	}

}
