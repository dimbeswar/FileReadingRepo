package com.readingfiles;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Filereadingmethods {
	
public static String getPropertyValue(String str,String path) {
	Properties prop = null;
	try {
		
		File file=new File(path);
		FileInputStream fis = new FileInputStream(file);
		prop = new Properties();
		prop.load(fis);	
		fis.close();
		
	}catch(FileNotFoundException e) {
		System.out.println("Please check the path of the file:"+e.getMessage());
	}
	catch (IOException e) {
		System.out.println("Input error: "+e.getMessage());
	}
	
	
	return prop.getProperty(str);
}

public void getExceldata() {}


public static  void readADocFile(String path) {
	
	try {
		
	FileReader fr = new FileReader(path);
	BufferedReader br=new BufferedReader(fr);
	
	String value1;
	
	while((value1=br.readLine())!=null) {
		
	System.out.println(value1);	
	}

	}catch(FileNotFoundException e) {
		
		System.out.println("Please check the path of the file:"+e.getMessage());
		
	}
	catch (IOException e) {		
		System.out.println("Input error: "+e.getMessage());
	}
}
		
	public String getExcelValue(String keyName,String sheetName,String excelpath) throws IOException {
		Map<String,String> mp = new LinkedHashMap<String,String>();
		FileInputStream fis = null;
		try {
			File file = new File(excelpath);
			fis = new FileInputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook(fis);
			XSSFSheet sheet = workbook.getSheet(sheetName);
			int total_rows=sheet.getLastRowNum();
			for(int i=1;i<=total_rows;i++) {
				
				XSSFRow row=sheet.getRow(i);				
			XSSFCell firstcell=row.getCell(0);
			XSSFCell secondcell = row.getCell(1);
			String firstcellValue= firstcell.getStringCellValue().toString();
			String secondcellValue =Integer.toString((int)secondcell.getNumericCellValue());
			mp.put(firstcellValue, secondcellValue);
			
				
			}
			
			
			}			
			
			
			
		catch(Exception e) {
			
		} finally {
			fis.close();
			
		}
		return mp.get(keyName);
		
	}			
	}


