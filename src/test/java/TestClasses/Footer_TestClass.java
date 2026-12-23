package TestClasses;

import org.testng.annotations.Test;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Base_Class;
import Base.Base_Footer_Link;
import Pages.Contact_Page;
import Pages.Footer_LinksPage;

public class Footer_TestClass {
	Footer_LinksPage footerlinks;
	WebDriver driver;
	Base_Class basobj;
	 Contact_Page obj;

	@BeforeMethod
	public void Methodname() throws IOException {
		footerlinks = new Footer_LinksPage();
		 basobj= new Base_Class(driver);
		  obj= new Contact_Page(driver);
	}

	public void hadh() throws IOException {
		
	}
	@Test
	public void testclass() throws IOException {
		File folder = new File(System.getProperty("user.dir") + "\\TestOutput");

		if (!folder.exists()) {
		    folder.mkdir();
		}
		Workbook book = new XSSFWorkbook();
		Sheet sheetname = book.createSheet("Test Results");

		Row header = sheetname.createRow(0);
		header.createCell(0).setCellValue("Link Name");
		header.createCell(1).setCellValue("Expected URL");
		header.createCell(2).setCellValue("Actual URL");
		header.createCell(3).setCellValue("Status");
		
		  List<String[]> results = footerlinks.FooterImportantLinks();
         int i=1;
		for(String[]data :results)
		{
			Row row=sheetname.createRow(i++);
			row.createCell(0).setCellValue(data[0]);
			row.createCell(1).setCellValue(data[1]);
			row.createCell(2).setCellValue(data[2]);
			row.createCell(3).setCellValue(data[3]);
			
		}
		 for (int j = 0; j < 4; j++) {
		        sheetname.autoSizeColumn(j);
		    }
		  FileOutputStream file = new FileOutputStream(folder+"\\Test Results.xlsx");
	
		  book.write(file);
		  file.close();
		  book.close();
		  System.out.println("Excel Report Generated Successfully!");
	
	}

}
