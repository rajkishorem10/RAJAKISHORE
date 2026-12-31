package com.lifesheild.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelLibray 
{
  public static String getStringDataFromCell(String sheet,int row,int cell) throws IOException
  {
	  FileInputStream fls=new FileInputStream("./src/test/resources/testdata/DEMO.xlsx");
	  Workbook wb=new XSSFWorkbook(fls);
	  String data=wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
	  wb.close();
	  return data;  
  }
  
  public static double getNumericDataFromCell(String sheet,int row,int cell) throws IOException
  {
	  FileInputStream fls=new FileInputStream("./testdata/DEMO.xlsx");
	  Workbook wb=new XSSFWorkbook(fls);
	  double data=wb.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
	  wb.close();
	  return data;  
  }
  
  public static Boolean getBooleanDataFromCell(String sheet,int row,int cell) throws IOException
  {
	  FileInputStream fls=new FileInputStream("./testdata/DEMO.xlsx");
	  Workbook wb=new XSSFWorkbook(fls);
	  Boolean data=wb.getSheet(sheet).getRow(row).getCell(cell).getBooleanCellValue();
	  wb.close();
	  return data;  
  }
  
  public static Date getSDateDataFromCell(String sheet,int row,int cell) throws IOException
  {
	  FileInputStream fls=new FileInputStream("./testdata/DEMO.xlsx");
	  Workbook wb=new XSSFWorkbook(fls);
	  Date data=wb.getSheet(sheet).getRow(row).getCell(cell).getDateCellValue();
	  wb.close();
	  return data;  
  }
}
