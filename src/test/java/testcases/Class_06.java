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
/*
 * Class 6: Boundary Value Testing

Test the application with min value: 0, 1
Maximum allowed number
Very large number (1000, 9999, etc.)
Validate: If Correct response received
 */

public class Class_06 {
	
	ReusableMethods m = new ReusableMethods();
	Locators loc;

	@BeforeMethod
	@Parameters("browser")
	public void launchapp(@Optional("chrome")String browser) throws Exception {
		m.applicationLaunch(browser);
		loc = PageFactory.initElements(m.driver, Locators.class);
        System.out.println("Application launched successfully");
	}

	@DataProvider (name="boundaryvaluedata")
	public Object [] [] data(){
		  return new Object[][] {
			    {"0", "1"},
		        {"1", "1"},
		        {"9999", "Infinity"},
		        {"1000", "Infinity"},		      
		  };
	}
	
	
@Test(description="Verify application behavior for minimum, maximum, and large inputs"
,groups= {"regression"},dataProvider = "boundaryvaluedata")
public void verifyBoundaryValues(String inputvalue, String expectedResult) throws Exception {
	
	loc.textbox.clear();
	loc.textbox.sendKeys(inputvalue);
	loc.calculatebutton.click();
	Thread.sleep(2000);
    String actualResult = loc.result.getText();

    Assert.assertTrue(actualResult.contains(expectedResult), "Incorrect response received for boundary value:"+inputvalue);
    System.out.println("Actual Result = " + actualResult);
}
		
	
	@AfterMethod
	public void closeapp() {
		m.applicationClose();
	}
}

