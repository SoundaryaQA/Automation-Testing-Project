package testcases;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.Locators;
import utilities.ReusableMethods;

public class Class_03 {

	
	ReusableMethods m = new ReusableMethods();
	Locators loc;

	@BeforeMethod
	@Parameters("browser")
	public void launchapp(@Optional("chrome")String browser) throws Exception {
		m.applicationLaunch(browser);
		loc = PageFactory.initElements(m.driver, Locators.class);

		System.out.println("Application launched successfully");
	}


	@DataProvider (name="factorialdata")
	public Object [] [] data(){
		  return new Object[][] {
		        {"4", "24"},
		        {"5", "120"},
		        {"6", "720"},
		        {"7", "5040"},
		        {"8", "40320"},
		        {"9", "362880"},
		        {"10", "3628800"}
	};
	}
	@Test (description="Data Driven testing (4 to 10) find out the factorial and verify the result"
			,groups= {"regression"},dataProvider = "factorialdata")
	public void verifyFactorialResult(String inputvalue, String expectedResult) throws Exception {
		
		loc.textbox.clear();
		loc.textbox.sendKeys(inputvalue);
		loc.calculatebutton.click();
		Thread.sleep(2000);
	    String actualResult = loc.result.getText();

	    Assert.assertTrue(actualResult.contains(expectedResult), "Factorial result validation failed");
	    System.out.println("Actual Result = " + actualResult);

		
	}
	@AfterMethod
	public void closeapp() {
		m.applicationClose();
	}
}

