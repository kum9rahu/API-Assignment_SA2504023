package com.TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class A38_EchoTrack_DataProvider {
	WebDriver driver;
	String loginurl,expurl;
	@Test(dataProvider = "logindata")
	public void f(String un, String us) throws InterruptedException {
		driver.findElement(By.id("txtCustomerID")).sendKeys(un);
		driver.findElement(By.id("txtPassword")).sendKeys(us);
		driver.findElement(By.id("Butsub")).click();;
		expurl=driver.getCurrentUrl();
		//Assert.assertEquals(expurl, loginurl);
		Assert.assertSame(expurl, loginurl);
		
	}
	@BeforeMethod
	public void beforeMethod() {
		driver.findElement(By.id("txtCustomerID")).clear();
	}

	@AfterMethod
	public void afterMethod() {
		if(driver.getCurrentUrl().contains("Login"))
		{
			System.out.println("Login Failed: "+driver.findElement(By.xpath("//span[text()=\"Invalid Username/Password\"]")).getText());
					
		}
		else
		{
			System.out.println("Logged in successfully ");
		}
		
	}


	@DataProvider
	public Object[][] logindata() {
		return new Object[][] {
			new Object[] { "rahu", "rahul123" },
			new Object[] { "admin", "admin123" },
			new Object[] { "test", "test123" },
			new Object[] { "Swarnlata", "Swarnlata#123" },
			new Object[] { "Swaroop", "Swaroop@123" },
		};
	}
	@BeforeTest
	public void beforeTest() {
		driver=new EdgeDriver();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		loginurl=driver.getCurrentUrl();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  
	}

	@AfterTest
	public void afterTest() {
		driver.close();
	}

}
