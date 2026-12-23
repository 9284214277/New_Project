package Utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShot_Exceldata {
	
	public static void takeScreenShot(WebDriver driver,String testName) {
		
		String path=System.getProperty("user.dir")+"\\ScreenShotReporet";
		File folder=new File(path);

		File sources = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		if (!folder.exists()) {
			folder.mkdirs();
		}
		System.out.println(path);
		File destination = new File(path,testName + "_" + time + ".png");
		try {
			FileHandler.copy(sources, destination);

			System.out.println("Screenshot captured successfully");
			 System.out.println("Destination path: "
	                    + destination.getAbsolutePath());

		} catch (Exception e) {
			System.out.println(e);
		}
	}
	
	

}
