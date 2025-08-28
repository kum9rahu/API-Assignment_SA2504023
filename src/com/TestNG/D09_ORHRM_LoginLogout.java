package com.TestNG;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D09_ORHRM_LoginLogout {
	WebDriver driver;
	@BeforeTest
	public void Launch_Browswer()

	{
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
	public void close_Browswer()
	{
		driver.close();
	}
	@Test
	public void logintoORHRM1() {
		driver.findElement(By.name("username")).sendKeys("admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@Test
	public void logintoORHRM2() {
		driver.findElement(By.name("username")).sendKeys("admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@Test
	public void logintoORHRM3() {
		driver.findElement(By.name("username")).sendKeys("rahul");
		driver.findElement(By.name("password")).sendKeys("rahul123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@BeforeMethod
	public void login()
	{
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@AfterMethod
	public void Logout()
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
