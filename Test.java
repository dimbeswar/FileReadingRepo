package com.readingfiles;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Test {

	public static void main(String[] args) throws IOException {
		String path = System.getProperty("user.dir")+"\\src\\test\\resources\\Client.properties";
		Filereadingmethods fr= new Filereadingmethods();
		String home =Filereadingmethods.getPropertyValue("Age", path);
		System.out.println(home);
	Filereadingmethods.readADocFile("C:\\Eclipseproject\\CoreJavaMavenproject\\src\\test\\resources\\test.txt");
		
	int[] intArray = {1, 2, 3};
	char[] charArray = {'a', 'b', 'c'};
	System.out.println(Arrays.toString(intArray).toString());
	System.out.println(Arrays.toString(charArray).toString());
	//1a,2b,3c
	
	String[] str = new String[intArray.length];
	
	//String value="";
	
	for(int i =0;i<str.length;i++) {
		
		str[i]= Integer.toString(intArray[i])+ charArray[i];
		//str[i]=value;
		
	}
	
System.out.println(Arrays.toString(str).toString());

String s="Java Programming Java Opps Java Java java";
int total_count=s.length();
System.out.println(s.replace("J", ""));
int total_count_withoutchars=s.replace("J", "").length();
int count=total_count-total_count_withoutchars;
System.out.println("Number of occurance:"+ count);


String[] dd = s.split(" ");

Map<String,Integer> mp =new LinkedHashMap<String,Integer>();

for(int x=0;x<dd.length;x++) {
	int xy=1;
	String values=dd[x];
	int xyz= mp.getOrDefault(values, 0)+xy;
	
	mp.put(values, xyz);
}
System.out.println(mp);


Set set2= new LinkedHashSet();
int v=1;
for(int kk=0;kk<dd.length;kk++) {
	String ffff=dd[kk].toLowerCase();
	if(set2.add(ffff)!=true) {
		v=v+1;
		
	}
	
	
}
System.out.println("The count is "+v);

//File fi = new File("C:\\Eclipseproject\\CoreJavaMavenproject\\src\\test\\resources\\test.xlsx");
//FileInputStream fis = new FileInputStream(fi);
//
//XSSFWorkbook wb  = new XSSFWorkbook(fis);
//XSSFSheet sheet= wb.getSheet("Sheet1");
//int lastrow = sheet.getLastRowNum();
//XSSFRow headerrow =sheet.getRow(1);
//int lastcell=(int)headerrow.getLastCellNum();
//Map<String, Integer> mp3= new LinkedHashMap<String, Integer>();
//
//
//
//for(int k1=1; k1<=lastrow;k1++) {
//	XSSFRow headerrow1 =sheet.getRow(k1);
//	
//		XSSFCell firstcell=headerrow1.getCell(0);
//		XSSFCell secondcell=headerrow1.getCell(1);
//		mp3.put(firstcell.getStringCellValue().toString(), (int)secondcell.getNumericCellValue());
////		System.out.println(firstcell.getStringCellValue().toString());
////		System.out.println((int)secondcell.getNumericCellValue());
//			
//	
//	
//	
//	
//}
//System.out.println(mp3);
////XSSFCell cell= headerrow.getCell(1);
////System.out.println((int)cell.getNumericCellValue()); // have done the typecasting 

String pathvalue = System.getProperty("user.dir")+"\\src\\test\\resources\\test.xlsx";
 String actualvalue=fr.getExcelValue("Dimbe", "Test", pathvalue);
 System.out.println(actualvalue);

	}
	}


