package TestClasses;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Base_Class;
import Pages.Contact_Page;
import Pages.HomePage;
import Utilities.ScreenShot_Exceldata;

public class Test_class extends Base_Class {

	HomePage page;
	Contact_Page contactpage;
	File file;
	FileInputStream input;
	Workbook workbook;
	Row row;
	String error;
	WebDriver driver;

	@BeforeMethod
	public void methodname() {
		page = new HomePage(driver);
		contactpage = new Contact_Page(driver);
	}

	@Test
	public void Homepage() throws EncryptedDocumentException, IOException {

		file = new File(
				"C:\\Users\\akshay.kshirsagar\\eclipse-workspace\\Climbax_Login\\src\\main\\resources\\TestData.xlsx");

		input = new FileInputStream(file);

		workbook = WorkbookFactory.create(input);
		Sheet sheet = workbook.getSheet("Sheet1");
		row = sheet.getRow(1);

		String value = row.getCell(0).getStringCellValue();
		String actualresult = page.isHomepageDisplayed();
		System.out.println("Actual Result: " + actualresult);
		AssertJUnit.assertEquals(actualresult, value);
		boolean logo = page.companylogo();
		Assert.assertTrue(logo, "Company logo is not displayed");

	}

	@Test
	public void verifyContactUs() {
		String firstname = row.getCell(1).getStringCellValue();
		String lastname = row.getCell(2).getStringCellValue();
		String emailname = row.getCell(3).getStringCellValue();
		String dropDownname = row.getCell(4).getStringCellValue();

		// Click Contact Us
		contactpage.clickContactUs();

		Assert.assertTrue(contactpage.verifyFirstNameLabel(), "First Name lable is not displayed");

		Assert.assertTrue(contactpage.verifyFirstNameField(), "First Name field is not displayed");

		contactpage.enterFirstName(firstname);

		Assert.assertTrue(contactpage.verifyLastNameField(), "Last Name field is not displayed");

		contactpage.enterLastName(lastname);

		Assert.assertTrue(contactpage.verifyEmailLabel(), "Email lable is not displayed");

		Assert.assertTrue(contactpage.verifyEmailField(), "Email field is not displayed");

		// Enter Email
		contactpage.enterEmail(emailname);

		// Verify Purpose of Contact
		Assert.assertTrue(contactpage.verifyPurposeOfContact(), "Purpose of Contact is not displayed");

		contactpage.dropDownList(dropDownname);
		error = contactpage.submitbutton();
		
		Assert.assertTrue(error.isEmpty(),"UI error found: " + error);

		Assert.fail("Form submission was unsuccessful: " + error);

		System.out.println("Contact Us test completed successfully");
	}

	
	
	@AfterMethod
	public void captureScreenshot(ITestResult result) {
	    if (result.getStatus() == ITestResult.FAILURE) {
	    	
	    	  String errormessage=result.getThrowable().getMessage();
	    	  if(errormessage.contains(error))
	    	  {
	    		  String testName = result.getName();
	  	        ScreenShot_Exceldata.takeScreenShot(driver,testName);
	    	  }
	    	 
	       
	    }
	}
}
