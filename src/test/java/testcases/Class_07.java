package testcases;

import org.openqa.selenium.WebDriver;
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
 * class 7:

Add one scenario to automate one of the detected bug
Issue:Terms and Conditions Link Redirects to Privacy Page Instead of Terms and Conditions Page
 */

public class Class_07 {

	
	ReusableMethods m = new ReusableMethods();
	Locators loc;

	@BeforeMethod
	@Parameters("browser")
	public void launchapp(@Optional("chrome")String browser) throws Exception {
		m.applicationLaunch(browser);
		loc = PageFactory.initElements(m.driver, Locators.class);
        System.out.println("Application launched successfully");
	}

	
	
@Test(description="Add one scenario to automate one of the detected bug",groups= {"regression"})
public void verifyTermsAndConditionsLinkBug() throws Exception {
	loc.termsandconditionlink.click();
	Thread.sleep(1000);
	String navigationurl=m.driver.getCurrentUrl();
	String expectedResult="https://qainterview.pythonanywhere.com/terms";
	System.out.println("Navigation URL is: "+navigationurl);
    Assert.assertEquals(navigationurl, expectedResult,"Terms and Conditions Link Redirects to Privacy Page Instead of Terms and Conditions Page");
	
}
			
	@AfterMethod
	public void closeapp() {
		m.applicationClose();
	}
}

