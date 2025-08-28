package com.WebDriverDemos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D40_HandlingShadow {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/?m=1");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,300)", " ");
		/*1.Get the xpath of shadow root
		 * 2.	And this control Is having a method named as getShadowRoot() 
		 * 3. and store this value in a special object named as SearchContext
		*/
	SearchContext SS=driver.findElement(By.xpath("//*[@id=\"shadow_host\"]")).getShadowRoot();
	//4. Now we should call SS.findelemet and use CSS Selector as XPATH WONT WORK IN shadow 
	//5. CSS Selector will [type="text"]
	SS.findElement(By.cssSelector("[type=\"text\"]")).sendKeys("Rahul123");
		

	}

}
