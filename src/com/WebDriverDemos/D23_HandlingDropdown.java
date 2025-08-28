package com.WebDriverDemos;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class D23_HandlingDropdown {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		/*
		 *Steps
				1.	Display the selected Country
               2.	Display total no of countries from the list
               3.	Display list of all the countries.
               4.	Select Canada from the list
               5.	Display the selected country.

		 */

		WebElement drplst=driver.findElement(By.id("country"));

		//To Handle drop down control -Select Class
		Select countries =new Select(drplst);

		//getFirstSelectedOption()-return the selected option from drop down list 
		System.out.println(countries.getFirstSelectedOption().getText());

		//getoptions()-Return list of all the options from the list 
		List <WebElement> cntrylst=countries.getOptions();
		System.out.println("Total Countries:"+ cntrylst.size());
		
		int i=0;
		for(WebElement cl:cntrylst)
		{
			System.out.println(i +". " +cl.getText());	
			i++;
		}

		//countries.selectByVisibleText("Canada");
		//countries.selectByValue("35");
		//countries.selectByContainsVisibleText("Can");
		countries.selectByIndex(196);
		System.out.println(countries.getFirstSelectedOption().getText());



	}

}
