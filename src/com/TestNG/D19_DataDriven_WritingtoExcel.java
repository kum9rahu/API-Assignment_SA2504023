package com.TestNG;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D19_DataDriven_WritingtoExcel {
	File file;
	FileOutputStream fos;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	
  @Test
  public void WritetoExcel() {
	  row=sheet.createRow(0);//will create 1st Row
	  cell=row.createCell(0);//will create 1st cell inside 1st row 
	  
	  //enter the data inside the cell
	  cell.setCellValue("Rahul");
  }
  @BeforeTest
  public void beforeTest() throws IOException {
	  file =new File("MyFirstfile.xlsx");
	  fos =new FileOutputStream(file);
	  wb=new XSSFWorkbook();//will create a workbook 
	  sheet =wb.createSheet("MySheet");//will create a sheet in workbook
  }
  

  @AfterTest
  public void afterTest() throws IOException {
	  wb.write(fos); //this will write the data into excel file now 
	  wb.close();
	  fos.close();
  }

}
