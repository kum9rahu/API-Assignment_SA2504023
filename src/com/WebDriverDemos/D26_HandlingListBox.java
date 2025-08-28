package com.WebDriverDemos;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class D26_HandlingListBox {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");

		WebElement lstbx=driver.findElement(By.id("multiselect1"));
		Select Cars=new Select(lstbx);

		List<WebElement>Carlst=Cars.getOptions();

		System.out.println("List of cars are: ");
		for(WebElement c:Carlst)
			System.out.println(c.getText());

		Cars.selectByVisibleText("Swift");
		Cars.selectByVisibleText("Hyundai");

		List<WebElement>SelCar=Cars.getAllSelectedOptions();
		System.out.println("Selected cars are :");
		for(WebElement sc:SelCar)
			System.out.println(sc.getText());
		
		Cars.deselectByVisibleText("Swift");
		List<WebElement>sCarl=Cars.getAllSelectedOptions();
		System.out.println("Selected cars  are left  :");
		for(WebElement sc:sCarl)
			System.out.println(sc.getText());
		
	}

}
