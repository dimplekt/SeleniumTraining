package org.datadriven;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExcelReadExample {

	public static void main(String[] args) throws IOException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		FileInputStream fis =new FileInputStream("TestData1.xlsx");
		Workbook w=new XSSFWorkbook(fis);
		Sheet sheet=w.getSheet("Login");
		
		for(int i=0;i<=sheet.getLastRowNum();i++) {
			Row row = sheet.getRow(i);
			String email=row.getCell(0).getStringCellValue();
			String password = row.getCell(1).getStringCellValue();
			driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
			
			driver.findElement(By.id("email")).sendKeys(email);
			driver.findElement(By.id("passwd")).sendKeys(password);
			driver.findElement(By.id("SubmitLogin")).click();
			
			if(driver.getTitle().contains("Welcome to my Account")) {
				System.out.println("Login Successfully"+email);
			}else {
				System.out.println("Login Failed"+email);
			}
		}		
		w.close();
		fis.close();
	}
}
