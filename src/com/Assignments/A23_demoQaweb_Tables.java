package com.Assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A23_demoQaweb_Tables {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/webtables");

		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,300)","");

		List<WebElement>Tablehdr = driver.findElements(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/div[3]/div[1]/div[1]/div"));

		//1.to display all header columns
		for(WebElement hdr:Tablehdr)
		{
			System.out.println(hdr.getText());
		}
		//2.Click on Add button
		driver.findElement(By.id("addNewRecordButton")).click();
		Thread.sleep(5000);
		//3.Enter all the data 

		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));

		//Wait till Registration form is visible 
		wait.until(ExpectedConditions.visibilityOfElementLocated((By.id("registration-form-modal"))));
		//First Name
		//driver.findElement(By.id("firstName"));
		//or
		driver.findElement(By.xpath("//label[text()='First Name']/following::input[1]")).sendKeys("Rahul");
		//Last Name
		driver.findElement(By.xpath("//label[text()='Last Name']/following::input[1]")).sendKeys("Kumar");
		//Email
		driver.findElement(By.xpath("//label[text()='Email']/following::input[1]")).sendKeys("rahulcoolmanit@gmail.com");
		//Age
		driver.findElement(By.xpath("//label[text()='Age']/following::input[1]")).sendKeys("39");
		//Salary
		driver.findElement(By.xpath("//label[text()='Salary']/following::input[1]")).sendKeys("2576899");
		//Department 
		driver.findElement(By.xpath("//label[text()='Department']/following::input[1]")).sendKeys("Information Technology");
		//Submit
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Submit']"))).click();
		
		//driver.findElement(By.xpath("//button[text()='Submit']")).click();

		//Wait till WebTable to  be open
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Web Tables']")));

		js.executeScript("window.scrollBy(0,200)","");
		
		//Getting all the Rows
		Thread.sleep(5000);
		// 2. XPath: locate the row by email text, then go to the parent row,
		//and find delete button (trash icon)
		WebElement delteuser=driver.findElement(By.xpath("//div[text()='rahulcoolmanit@gmail.com']/ancestor::div[@role='row']//span[@title='Delete']"));
		
		delteuser.click();
		
		//Verify -and display 		
		List<WebElement>deletedUser=driver.findElements(By.xpath("//div[text()='rahulcoolmanit@gmail.com']"));
		if(deletedUser.isEmpty())
		{
			System.out.println("Record Deleted Successfully");
		}
		else
		{
			System.out.println("Record can not be deleted");
		}
			
		//driver.close();
	}

}
