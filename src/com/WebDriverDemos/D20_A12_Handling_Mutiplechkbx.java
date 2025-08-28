package com.WebDriverDemos;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class D20_A12_Handling_Mutiplechkbx {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://echoecho.com/htmlforms09.htm");
	
	List <WebElement> mulchkbx= driver.findElements(By.cssSelector("[name^=\"option\"]"));
	for(WebElement l:mulchkbx)
	{
		
		System.out.println(l.getAttribute("value")+" :Before isselected:" + l.isSelected());
		System.out.println(l.getAttribute("value")+ " :Before isenabled:" + l.isEnabled());
		System.out.println(l.getAttribute("value")+ " :Before isdisplayed:" + l.isDisplayed());
		if(l.isSelected()!=true)
		{
			l.click();
		}
		//Thread.sleep(5000);
		System.out.println(l.getAttribute("value")+" :After  isselected:" +l.isSelected());
		System.out.println(l.getAttribute("value")+" :After   isenabled:" + l.isEnabled());
		System.out.println(l.getAttribute("value")+" :After  isdisplayed:" + l.isDisplayed());
	}
	
		}
	}

	

