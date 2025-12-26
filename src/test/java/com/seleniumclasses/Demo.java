package com.seleniumclasses;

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

public class Demo {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		FileInputStream fis=new FileInputStream("TestData.xlsx");
		Workbook w=new XSSFWorkbook(fis);
		Sheet sheet = w.getSheet("Login");
		
		for(int i=0;i<=sheet.getLastRowNum();i++) {
		Row row=sheet.getRow(i);
		String email = row.getCell(0).getStringCellValue();
		String password = row.getCell(1).getStringCellValue();		
		driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
		Thread.sleep(3000);
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("passwd")).sendKeys(password);		
		driver.findElement(By.id("SubmitLogin")).click();	
		Thread.sleep(3000);
		
		if(driver.getTitle().contains("Welcome")) {
			System.out.println("Login successfully"+email);
		}else {
			System.out.println("Login failed" +email);
		}	
		}
		
		w.close();
		fis.close();
		
		
	}
}
