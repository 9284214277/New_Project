package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import Utilities.ScreenShot_Exceldata;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_Class {
	private WebDriver driver ;
	 

	public Base_Class() throws IOException {

		Properties pro = new Properties();
		try (FileInputStream input = new FileInputStream("src/test/resources/Property.properties");) {
			pro.load(input);
		}
		String url=pro.getProperty("URL");
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();

		options.addArguments("--start-maximized");

		driver = new ChromeDriver(options);
		

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
		
		
		driver.get(url);
          

	}

	@AfterClass
	public void closeBrowser() {
		if (driver!= null) {
			driver.quit();
			
		}
	}

}
