package Pages;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.ScreenShot_Exceldata;

public class HomePage {

	WebDriver driver;

	@FindBy(xpath = "//header//span[text()='Climbax Entertainment Logo']")
	private WebElement homepage;
	
	

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String isHomepageDisplayed() {

		String textvalue = homepage.getText();
		System.out.println(textvalue);
		return textvalue;
	}
	
  public boolean companylogo()
  {
	  return homepage.isDisplayed();
  }

}
