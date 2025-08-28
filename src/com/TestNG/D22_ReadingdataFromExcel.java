package com.TestNG;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D22_ReadingdataFromExcel {
	String path="ExcelFiles\\LoginRun_List.xlsx";
	File file;
	FileInputStream fis;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	
  @Test(enabled=false)
  public void ReadData() {
	  row = sheet.getRow(0);
	  cell= row.getCell(0);
	  //will read the data from 1st row and 1st cell and print it 
	  System.out.println(cell.getStringCellValue());
	  
	//will read the data from 1st row and 2st cell and print it 
	  cell= row.getCell(1);
	  System.out.println(cell.getStringCellValue());
	  
	//will read the data from 1st row and 3rd cell and print it
	  cell=row.getCell(2);
	  System.out.println(cell.getStringCellValue());
	  
	 //Another way to read 
	 //read 2nd row data 
	  System.out.println(sheet.getRow(1).getCell(0).getStringCellValue());
	  System.out.println(sheet.getRow(1).getCell(1).getStringCellValue());
	  System.out.println(sheet.getRow(1).getCell(2).getStringCellValue());
  }
  @Test(enabled=true)
  public void readLoginData()
  {
	  int rows=sheet.getPhysicalNumberOfRows();             //will the total rows 
	  int cells=sheet.getRow(0).getPhysicalNumberOfCells();  //will return total cells 
	  for(int i=0;i<rows;i++)
	  {
		  row=sheet.getRow(i);
		  for(int j=0;j<cells;j++)
		  {
			  cell=row.getCell(j);
			  System.out.println(cell.getStringCellValue());
		  }
	  }
  }
  @BeforeTest
  public void beforeTest() throws IOException {
	  file =new File(path);
	  fis=new FileInputStream(file);
	  wb=new XSSFWorkbook(fis);//As we are reading the data 
	  sheet=wb.getSheet("LoginDetails");
  }

  @AfterTest
  public void afterTest() throws IOException {
	  wb.close();
	  fis.close();
	 
  }

}
