package WebTable_TestClasses;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Webtable_baseclass;
import Pages.WebTable;

public class webtable extends Webtable_baseclass{
	
	WebTable name;
	@BeforeMethod
	public void methodcall()
	{
		name=new WebTable(driver);
	}
	
	@Test
	public void testclass()
	{
		name.verify_the_tablename();
		name.rowandcells();
		
	}
	

}
