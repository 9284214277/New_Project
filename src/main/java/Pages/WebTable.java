package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebTable {

	static WebDriver driver;

	public WebTable(WebDriver driver) {
		this.driver = driver;
	}

	public void verify_the_tablename() {
		WebElement tablename = driver.findElement(By.xpath("//*[text()='Web Tables']"));

		if (tablename.isDisplayed()) {
			System.out.println(tablename.getText());
		} else {
			System.out.println("table name is not matched" + tablename.getText());
		}

	}

	public void rowandcells() {
		List<WebElement> rows = driver.findElements(By.tagName("//tr"));
		System.out.println(rows.size());
		boolean found = false;
		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("//tr//td"));
			for (WebElement cell : cells) {
				String value = cell.getText();

				if (value.equals("Compliance")) {
					found = true;
					break;
				} else {
					found = false;
				}

			}
		}
		if (found) {
			System.out.println("Element is found");
		} else {
			System.out.println("Element is not found");
		}

	}

}
