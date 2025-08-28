package com.TestNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class D08_DataProviderDemo {
  @Test(dataProvider = "dp")
  public void f(String n, String s) {
	  System.out.println(n);
	  System.out.println(s);
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "rahul", "a" },
      new Object[] { "rahul2", "b" },
      new Object[] { "test", "c" },
    };
  }
  @BeforeTest
  public void beforeTest() {
	  System.out.println("Before-Test");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("After-Test");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("Before-Method");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("After-Method");
  }
}
