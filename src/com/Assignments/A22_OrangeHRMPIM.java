package com.Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A22_OrangeHRMPIM {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Launch the web site
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		//Login 
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys("admin");//User id
		driver.findElement(By.name("password")).sendKeys("admin123");//Password 

		driver.findElement(By.cssSelector("[type=\"submit\"]")).click(); //Login 

		//Click on PIM
		driver.findElement(By.xpath("//span[text()='PIM']/parent::a")).click();

		//click on add
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

		driver.findElement(By.name("firstName")).sendKeys("Rahul");//First Name

		driver.findElement(By.name("middleName")).sendKeys("Kr");//Middle Name

		driver.findElement(By.name("lastName")).sendKeys("Mehta"); //Last Name 

		//Concept of Preceding & Following to get the xpath 
		//*[@id="app"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span
		///
		//driver.findElement(By.xpath("//span[text()='Create Login Details']/preceding::div[@class='oxd-checkbox-wrapper'][1]")).click();
		driver.findElement(By.cssSelector("[class^='oxd-switch-input']")).click();

		driver.findElement(By.xpath("//label[text()='Username']/following::input[1]")).sendKeys("kum7rahu");//Username

		JavascriptExecutor js =(JavascriptExecutor)driver;

		js.executeScript("window.scrollBy(0,300)", "");//Scroll down vertically 

		driver.findElement(By.xpath("//label[text()='Password']/following::input[1]")).sendKeys("test@1234");//Password

		driver.findElement(By.xpath("//label[text()='Confirm Password']/following::input[1]")).sendKeys("test@1234");//Confirm Password

		//save

		driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

		//Logout
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();

		driver.findElement(By.linkText("Logout")).click();

		//Login -

		driver.findElement(By.name("username")).sendKeys("kum7rahu");
		driver.findElement(By.name("password")).sendKeys("test@1234");
		driver.findElement(By.cssSelector("[type=\"submit\"]")).click();

		System.out.println(driver.getCurrentUrl());
		//Display name of employee on logout link

		System.out.println("Logged in user is  : "+ driver.findElement(By.cssSelector("[class=oxd-userdropdown-name]")).getText());

		//click on My info
		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[3]/a/span")).click();
		//driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();

		//Display the Employee ID

		//label[text()='Employee Id']: Finds the label node with exact text.

		//following::input[1]: Selects the first input field that appears after the label node anywhere in the DOM.

		Thread.sleep(2000);

		System.out.println("Employee id is :" +driver.findElement(By.xpath("//label[text()=\"Employee Id\"]/following::input[1]")).getAttribute("value"));

		//q.Logout
		Thread.sleep(5000);

		driver.findElement(By.cssSelector("[class=oxd-userdropdown-name]")).click();
		driver.findElement(By.linkText("Logout")).click();

		//r.Login with admin

		Thread.sleep(5000);
		driver.findElement(By.name("username")).sendKeys("admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type=\"submit\"]")).click();

		//s.	Click on Admin
		driver.findElement(By.xpath("//span[text()=\"Admin\"]/parent::a")).click();
		//t.	Enter user name

		//locate the control where label is employee id and following take the first input and get the text
		driver.findElement(By.xpath("//label[text()='Username']/following::input[1]")).sendKeys("kum7rahu");

		//u.	Click on Search 
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

		//v.	Delete the record displayed

		js.executeScript("window.scrollBy(0,200)", " ");

		//Select the record 
		driver.findElement(By.cssSelector("[class^=oxd-checkbox-input]")).click();

		//by using RELATIVE XPATH //tag[@Attribute ="path"][index no ]-> to make unique 
		//Delete button 
		driver.findElement(By.xpath("//button[@class=\"oxd-icon-button oxd-table-cell-action-space\"][1]")).click();

		Thread.sleep(2000);
		//confirm alert to delete

		driver.findElement(By.xpath("//button[normalize-space()='Yes, Delete']")).click();
	
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[class=oxd-userdropdown-name]"))).click();
		//driver.findElement(By.className("[class=oxd-userdropdown-name]")).click();
		
		driver.findElement(By.linkText("Logout")).click();


	}

}
