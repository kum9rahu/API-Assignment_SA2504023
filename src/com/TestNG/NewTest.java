package com.TestNG;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	File file;
	FileOutputStream fos;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
  @Test
  public void WriteToExcel() {
	  row=sheet.createrow(0);
  }
  @BeforeTest
  public void beforeTest() throws FileNotFoundException {
	  file =new File("MyFirstFile.xlsx");
	  fos = new FileOutputStream(file);
	  wb=new XSSFWorkbook();
	  sheet=wb.createSheet("MySheet1");
  }	

  @AfterTest
  public void afterTest() {
  }

}
