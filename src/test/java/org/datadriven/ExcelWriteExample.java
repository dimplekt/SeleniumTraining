package org.datadriven;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriteExample {

public static void main(String[] args) throws IOException {
	String path="TestData1.xlsx";
	FileInputStream fis=new FileInputStream(path);
	Workbook w= new XSSFWorkbook(fis);
	Sheet sheet = w.getSheet("Results");
	
	//row 0, col 0(0,0) =A1
	Row row=sheet.getRow(1);
	if(row==null) {
		row = sheet.createRow(1);
	}
	
	//row 1,col 0 (1,0) = A2
	Cell cell=row.getCell(0);
	if(cell==null) {
		cell =row.createCell(0);
	}
	
	cell.setCellValue("Sarvesh");
    String value1=cell.getStringCellValue();
    System.out.println("A2 cell: "+value1);
    
    //row 1, col1 (1,1) = B2
    Cell cell1 = row.getCell(1);
    if(cell1==null) {
		cell1 =row.createCell(1);
	}
	
    cell1.setCellValue("Surya");
    String value2=cell1.getStringCellValue();
    System.out.println("B2 cell: "+value2);
	
    fis.close();
    
    FileOutputStream fos=new FileOutputStream(path);
    w.write(fos);
    w.close();
    fos.close();
	}
}
