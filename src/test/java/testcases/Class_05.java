package testcases;

import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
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
 * Class 5: Negative Testing

Create automated tests for invalid inputs:

Blank input and click Calculate
Enter special characters (@#$%)
Enter alphabets (abc)
Enter decimal value (10.5)
Enter negative number (-5)

Validate:

Error message displayed
Application does not crash
 */

public class Class_05 {
	

	ReusableMethods m = new ReusableMethods();
	Locators loc;

	@BeforeMethod
	@Parameters("browser")
	public void launchapp(@Optional("chrome")String browser) throws Exception {
		m.applicationLaunch(browser);
		loc = PageFactory.initElements(m.driver, Locators.class);
        System.out.println("Application launched successfully");
	}

	@DataProvider (name="factorialinvaliddata")
	public Object [] [] data(){
		  return new Object[][] {
			    {"", "Please enter an integer"},
		        {"@#$%", "Please enter an integer"},
		        {"abc", "Please enter an integer"},
		        {"10.5", "Please enter an integer"},
		        {"-5", "Please enter an integer"},
		  };
	}
	
	
@Test(description="Negative Testing-Create automated tests for invalid inputs:"
,groups= {"regression"},dataProvider = "factorialinvaliddata")
public void verifyInvalidInput(String inputvalue, String expectedResult) throws Exception {
	WebDriverWait w = new WebDriverWait(m.driver, Duration.ofSeconds(20));

	loc.textbox.clear();
	loc.textbox.sendKeys(inputvalue);
	w.until(ExpectedConditions.elementToBeClickable(loc.aboutlink));
	loc.calculatebutton.click();
	
    String actualResult = loc.invaliddata.getText();

    Assert.assertTrue(actualResult.contains(expectedResult), "Incorrect error message displayed for invalid input");
    Assert.assertTrue(loc.calculatebutton.isDisplayed(),"Application crashed after entering invalid input");
    System.out.println("Actual Result = " + actualResult);
}
		
	
	@AfterMethod
	public void closeapp() {
		m.applicationClose();
	}
}


