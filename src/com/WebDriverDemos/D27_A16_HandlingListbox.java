package com.WebDriverDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class D27_A16_HandlingListbox {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/?m=1");
		driver.findElement(By.id("name")).sendKeys("Rahul Kumar");//Name
		driver.findElement(By.id("email")).sendKeys("kum9.rahul@yahoo.com");//Email
		driver.findElement(By.id("phone")).sendKeys("9986627809");//Phone
		driver.findElement(By.id("textarea")).sendKeys("Amanora Park town -Pune -411028");//Address
		driver.findElement(By.id("male")).click();//Gender
		WebElement day=driver.findElement(By.id("thursday"));//Day of Birth
		if(day.isSelected()==false)
		{
			day.click();
		}
		//Country Drop down
		WebElement CntryDrp=driver.findElement(By.id("country"));
		Select Country=new Select(CntryDrp);
		Country.selectByVisibleText("India");
		
		//Colors List Box
		WebElement ColorLst=driver.findElement(By.id("colors"));
		Select Colors=new Select(ColorLst);
		Colors.selectByVisibleText("Red");
		Colors.selectByVisibleText("Blue");
		Colors.selectByVisibleText("Green");
		
		//Animal List Box
		WebElement AnimalLst=driver.findElement(By.id("animals"));
		Select Animals=new Select(AnimalLst);
		Animals.selectByVisibleText("Dog");
		Animals.selectByVisibleText("Lion");
		Animals.selectByVisibleText("Cheetah");
		
		
		
	}

}
