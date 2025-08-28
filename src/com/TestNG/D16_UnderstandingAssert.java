package com.TestNG;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class D16_UnderstandingAssert {
  @Test
  public void f() {
	  String name ="Rahul";
	  //Assert.assertTrue(name.contains("rahul"));
	  //System.out.println("TestEnds ");
	  SoftAssert ast =new SoftAssert();
	  ast.assertTrue(name.contains("rahul"));
	  System.out.println("TestEnds ");
	  ast.assertAll();
	 
  }
  
}
