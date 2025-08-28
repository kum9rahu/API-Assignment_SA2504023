package com.TestNG;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class D11_AssertionDemo {
	WebDriver driver;
	String expUrl="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index",acturl;

	@Test(dataProvider = "getLoginData")
	public void f(String un, String ps) throws InterruptedException {
		driver.findElement(By.name("username")).sendKeys(un);
		driver.findElement(By.name("password")).sendKeys(ps);
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		//Assertion - During test execution we check if want to see the report passed or failed 
		acturl=driver.getCurrentUrl();
		//Assert.assertEquals(expUrl, acturl);//Method-1 
		//Assert.assertEquals(expUrl, acturl,"Invalid credentials");//Method-2 with message 
		Assert.assertTrue(acturl.contains("dash"),"Invalid credential");

		Thread.sleep(2000);
	}
	@BeforeMethod
	public void login() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@AfterMethod
	public void Logout() {
		{
			if(driver.getCurrentUrl().contains("dashboard"))
			{
				System.out.println("Logout successfully");
				driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
				driver.findElement(By.linkText("Logout")).click();
			}
			else
			{
				System.out.println("Logout Failed due to " + driver.findElement(By.xpath("//div[@id='app']//p[text()='Invalid credentials']")).getText() );
			} 
		}
	}


	@DataProvider
	public Object[][] getLoginData() {
		return new Object[][] {
			new Object[] { "admin", "admin123" },

			new Object[] { "admin", "admin123" },
			new Object[] { "rahu", "rahu123" },
		};
	}

	@BeforeTest
	public void beforeTest() {
		Map<String, Object>pref = new HashMap<>();
		pref.put("profile.credentials_enable_serve", false);
		pref.put("profile.password_manager_leak_detection", false);
		ChromeOptions op = new ChromeOptions();
		op.setExperimentalOption("prefs", pref);

		driver = new ChromeDriver(op);
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterTest
	public void afterTest() {
		driver.close();
	}

}
