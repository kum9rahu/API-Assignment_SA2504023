package com.TestNG;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class D20_WritingtoExcel_Demo2 {
	File file;
	FileOutputStream fos;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;

	@Test
	public void Writedata() {
		row= sheet.createRow(0);       //create 1st row 
		cell=row.createCell(0);        //create 1st cell 
		cell.setCellValue("Ranjeet");  //set the value in the first row first cell 

		//row= sheet.createRow(0);//it will again create first row and ranjeet will removed 
		cell=row.createCell(1);         //create 2nd cell
		cell.setCellValue("Mehta");     //set the value in the first row 2nd  cell 

		row=sheet.createRow(1);         //Create the 2nd row
		cell=row.createCell(0);         //crate the 1st cell in 2nd row 
		cell.setCellValue("Swaroop");  //set the value in the 2nd row first cell 

		cell=row.createCell(1);         //create 2nd cell
		cell.setCellValue("Maurya");     //set the value in the first row 2nd  cell 


		//another way to write above lines of code in a single line
		sheet.createRow(2).createCell(0).setCellValue("Swarnlata");//will create 3rd row ,1st cell, and set the value
		sheet.getRow(2).createCell(1).setCellValue("Prasad");//will get the 3rd row as it's already created above, created the 2nd cell and set the value 
	}
	@BeforeTest
	public void beforeTest() throws FileNotFoundException {
		file =new File("ExcelFiles\\Friends_List.xlsx");
		fos=new FileOutputStream(file);
		wb=new XSSFWorkbook();
		sheet=wb.createSheet("Mysheet1");
	}

	@AfterTest
	public void afterTest() throws IOException {
		wb.write(fos);
		wb.close();
		fos.close();
	}

}
