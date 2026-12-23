package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Contact_Page {
private	WebDriver driver;

	@FindBy(xpath = "//header//div[contains(@class,'hidden')]/a[text()='Contact Us']")
	private WebElement contact_Us;
	@FindBy(xpath = "//*[text()='First Name']")
	private WebElement FirstName_Text;
	@FindBy(xpath = "//*[text()='First Name']//following::input[@id='firstname']")
	private WebElement FirstName_TextFiled;
	@FindBy(xpath = "//*[text()='Last Name']")
	private WebElement LastName_Text;
	@FindBy(xpath = "//*[text()='First Name']//following::input[@id='lastname']")
	private WebElement LastName_TextFiled;
	@FindBy(xpath = "//*[text()='Your Email']")
	private WebElement Email_Text;
	@FindBy(xpath = "//*[text()='Your Email']//following::input[@id='email']")
	private WebElement Email_TextFiled;
	@FindBy(xpath = "//*[text()='Purpose of Contact']")
	private WebElement Purpose_of_Contact;
	@FindBy(xpath = "//*[@id='purpose_of_contact']")
	private WebElement DropDownClick;
	@FindBy(xpath = "//*[text()='Submit']")
	private WebElement submit;
	@FindBy(xpath = "//*[contains(text(),'Error sending data:')]")
	private WebElement errorMessage;

	public Contact_Page(WebDriver driver1) {
		this.driver = driver1;
		PageFactory.initElements(driver, this);
	}

	public void clickContactUs() {
		contact_Us.click();
	}

	public boolean verifyFirstNameLabel() {
		return FirstName_Text.isDisplayed();
	}

	public boolean verifyFirstNameField() {
		return FirstName_TextFiled.isDisplayed();
	}

	public void enterFirstName(String firstname) {
		FirstName_TextFiled.sendKeys(firstname);
	}

	public boolean verifyLastNameField() {
		return LastName_Text.isDisplayed();
	}

	public void enterLastName(String lastname) {
		LastName_TextFiled.sendKeys(lastname);
	}

	public boolean verifyEmailLabel() {
		return Email_Text.isDisplayed();
	}

	public boolean verifyEmailField() {
		return Email_TextFiled.isDisplayed();
	}

	public void enterEmail(String emailname) {
		Email_TextFiled.sendKeys(emailname);
	}

	public boolean verifyPurposeOfContact() {
		return Purpose_of_Contact.isDisplayed();
	}

	public void dropDownList(String dropDownname) {
		DropDownClick.click();
		Select select = new Select(DropDownClick);
		List<WebElement> list = driver.findElements(By.xpath("//*[@id='purpose_of_contact']/option"));
		System.out.println(list.size());
		for (WebElement name : list) {
			String values = name.getText();
			if (values.equalsIgnoreCase(dropDownname)) {
				select.selectByVisibleText(values);
				System.out.println("Option selected: " + values);

				break;
			}

		}
	}

	public String submitbutton() {

		if (submit.isEnabled()) {
			submit.click();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(errorMessage));
			String error = errorMessage.getText();

			System.out.println("Validation message: " + error);
			return error;
		} else {
			return "Submit button is disabled";

		}
	}

}
