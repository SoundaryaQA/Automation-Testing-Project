package testcases;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.Locators;
import utilities.ReusableMethods;
/*
 * Class 2: 
(@Test -> 3)
Verify the Placeholder in Textbox is = 'Enter an integer'
Verify the Title of the page contains = 'Factorial' 
Verify the URL contains = 'https'
 */

public class Class_02 {


		ReusableMethods m = new ReusableMethods();
		Locators loc;

		@BeforeMethod
		@Parameters("browser")
		public void launchapp(@Optional("chrome")String browser) throws Exception {
			m.applicationLaunch(browser);
			loc = PageFactory.initElements(m.driver, Locators.class);

			System.out.println("Application launched successfully");
		}

		@Test (description="Verify the Placeholder in Textbox is = 'Enter an integer'",groups= {"regression"})
		public void verifyPlaceholder() {
		String placeholder=	loc.textbox.getAttribute("placeholder");
		Assert.assertEquals(placeholder, "Enter an integer","Placeholder validation failed");
		System.out.println(placeholder);
		}
		
		@Test (description="Verify the Title of the page contains = 'Factorial'",groups= {"regression"})
		public void verifyTitle() {
			m.appTitle("Factorial");
		}
		
		@Test (description="Verify the URL contains = 'https'",groups= {"regression"})
		public void verifyURL() {
			m.appUrl("https");
		}
		
		@AfterMethod
		public void closeapp() {
			m.applicationClose();
		}
	}

	
