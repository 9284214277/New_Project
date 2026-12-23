package Pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Footer_LinksPage {

	WebDriver driver;

	@FindBy(xpath = "//header[contains(@class,'custom-header')]//following::a[text()='Home']")
	private WebElement Homepage;
	@FindBy(xpath = "//*[text()='Important Links']")
	private WebElement FooterImportantLinks;

	public Footer_LinksPage() {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public String isHomepageDisplayed() {

		String textvalue = Homepage.getText();
		System.out.println(textvalue);
		return textvalue;
	}
	
	public List<String[]> FooterImportantLinks() {

		Actions action=new Actions(driver);
	    action.moveToElement(FooterImportantLinks).perform();
	    List<String[]> results = new ArrayList<>();

	    String baseURL =driver.getCurrentUrl();

	    String xpath = "//div[contains(@class,'footer-section')]" +
	                   "[.//h6[text()='Important Links']]" +
	                   "//ul[@class='footer-links']//a";
	    
        	    

	    // Find all footer links
	    List<WebElement> links = driver.findElements(By.xpath(xpath));


	    System.out.println("Total Links: " + links.size());

	    for (int i = 0; i < links.size(); i++) {

	        // Get link name and expected URL
	        String linkName = links.get(i).getText();
	        String expectedURL = links.get(i).getAttribute("href");

	        // Open expected URL
	        driver.navigate().to(expectedURL);

	        // Get actual URL
	        String actualURL = driver.getCurrentUrl();

	        // Check URL
	        String status = "FAIL";

	        if (expectedURL.equalsIgnoreCase(actualURL)) {
	            status = "PASS";
	        }

	        System.out.println(linkName + " : " + status);

	        results.add(new String[]{linkName, expectedURL, actualURL, status});


	        driver.navigate().to(baseURL);
	        action.moveToElement(FooterImportantLinks).perform();

	        links = driver.findElements(By.xpath(xpath));
	    }

	    return results;
	}
	
}

	
	

