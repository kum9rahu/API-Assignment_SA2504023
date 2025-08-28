package com.TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D18_Client_bestPractice_Page_FactoryCall  {
	WebDriver driver;
	RediffRegstnUtility_PageFactory redf;
  @Test
  public void registratin () {
	  redf.setfname("Rahul Kumar");
	  redf.setmailid("kum9.rahul");
	  redf.setpass("test123");
	  redf.setcnfpass("test123");
	  redf.setdob("09", "DEC", "1984");
  }
  @Test
  public void registratin2 () {
	  redf.setfname("chandan Kumar");
	  redf.setmailid("chnaf.rahul");
	  redf.setpass("xxx123");
	  redf.setcnfpass("xxx123");
	  redf.setdob("19", "DEC", "1992");
  }
  @BeforeMethod
  public void refresh()
  {
	driver.navigate().refresh();  
  }
  @BeforeTest
  public void beforeTest() {
	   driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Launch the web site
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

		//Create the object class -need to call the method so need reference 
		redf =new RediffRegstnUtility_PageFactory(driver);
  }

  @AfterTest
  public void afterTest() {
  }

}
