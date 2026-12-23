package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Webtable_baseclass {

//	
//	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
//
//	public WebDriver getdriver() {
//		return driver.get();
//	}
	 WebDriver driver;


	@BeforeClass
	public void launchBrowser() throws IOException {

		Properties pro = new Properties();
		try (FileInputStream input = new FileInputStream("src/test/resources/Property.properties");) {
			pro.load(input);
		}
		System.out.println("system of this");
		String url1 = pro.getProperty("WebTableURL");
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();

		options.addArguments("--start-maximized");

		driver = new ChromeDriver(options);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(url1);

	}

	@AfterClass
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}

}
