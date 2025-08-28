package com.WebDriverDemos;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class D45_HandlingFileUpload_Robot {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver= new EdgeDriver();
		driver.get("https://sampleapp.tricentis.com/101/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.linkText("Automobile")).click();
		driver.findElement(By.partialLinkText("Insurant")).click();
		driver.findElement(By.id("open")).click();
		
		//To Handle this kind of upload where during inspect if type="file" is not there then in this case we
		//need to take care by Manual click /tab in how many times or menu it locate the doc in windows upload pop-up
		
		//Robot Is class from java.awt package which is used perform keyboard actions 
		//like pressing tab, enter, down arrow key, up arrow key
		Robot rbt=new Robot();
		//Thread.sleep(500);
		//rbt.keyPress(KeyEvent.VK_TAB);//This alone will hit one tab - we need to use thread.sleep for 5 sec before
		for(int i=1;i<=10;i++)
		{
			Thread.sleep(500);
			rbt.keyPress(KeyEvent.VK_TAB);
		}
		//now we need to array down key tab
		Thread.sleep(500);
		rbt.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(500);
		rbt.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(500);
		rbt.keyPress(KeyEvent.VK_DOWN);
		
		Thread.sleep(500);
		rbt.keyPress(KeyEvent.VK_ENTER);

		
			Thread.sleep(500);
			rbt.keyPress(KeyEvent.VK_TAB);
			
			Thread.sleep(500);
			rbt.keyPress(KeyEvent.VK_DOWN);
			Thread.sleep(500);
			rbt.keyPress(KeyEvent.VK_DOWN);
			Thread.sleep(500);
			rbt.keyPress(KeyEvent.VK_DOWN);
			
			Thread.sleep(500);
			rbt.keyPress(KeyEvent.VK_ENTER);
		
	}

}
