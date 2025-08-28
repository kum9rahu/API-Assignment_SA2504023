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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class D21_WritingdatatoExcel_DataProvider {
	String path = "ExcelFiles\\LoginRun_List.xlsx";
	File file;
	FileOutputStream fos;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	int index=0;
	@Test(dataProvider = "Login")
	public void f(String un, String ps, String res) 
	{
		sheet.createRow(index).createCell(0).setCellValue(un);
		sheet.getRow(index).createCell(1).setCellValue(ps);
		sheet.getRow(index).createCell(2).setCellValue(res);
		index++;
	}

	@DataProvider
	public Object[][] Login() {
		return new Object[][] {
			new Object[] { "User", "Password","Result" },
			new Object[] { "admin", "admin123","Not Run" },
			new Object[] { "RAHUL", "kumar123","Not Run" },
			new Object[] { "swarna", "satya123","Not Run" },
			new Object[] { "Mayur", "Mayur@123","Not Run" },
		};
	}
	@BeforeTest
	public void beforeTest() throws FileNotFoundException {
		file =new File(path);
		fos=new FileOutputStream(file);
		wb=new XSSFWorkbook();
		sheet=wb.createSheet("LoginDetails");
	}

	@AfterTest
	public void afterTest() throws IOException {
		wb.write(fos);
		wb.close();
		fos.close();
	}

}
