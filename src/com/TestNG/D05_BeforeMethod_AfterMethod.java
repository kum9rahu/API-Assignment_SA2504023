package com.TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D05_BeforeMethod_AfterMethod {
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("Before Test");
	}
	
	@AfterTest
	public void AfterTest()
	{
		System.out.println("After Test");
	}
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Before Method");
	}
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println("After Method");
	}
	@Test
	public void test1() {
		System.out.println("Test-1");
	}
	@Test
	public void test2() {
		System.out.println("Test-2");
	}

	@Test
	public void test3() {
		System.out.println("Test-3");
	}

	@Test
	public void test4() {
		System.out.println("Test-4");
	}


}
