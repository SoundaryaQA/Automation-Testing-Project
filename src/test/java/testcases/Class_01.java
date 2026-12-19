package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.Locators;
import utilities.ReusableMethods;

/*
 * Class_01:
Validation All the necessary UI Elements are Present and Clickable (Textbox, Calculate Button, About, 
Terms and Condition and Privacy Link)
*/

public class Class_01 {

	ReusableMethods m = new ReusableMethods();
	Locators loc;

	@BeforeMethod
	@Parameters("browser")
	public void launchapp(@Optional("chrome")String browser) throws Exception {
		m.applicationLaunch(browser);
		loc = PageFactory.initElements(m.driver, Locators.class);

		System.out.println("Application launched successfully");
	}

	@Test (description="Validation All the necessary UI Elements are Present and Clickable (Textbox, Calculate Button, About, Terms and Condition and Privacy Link)"
			,groups = {"regression"})
	public void verifyAllUIElements() {
		m.isDisplayed(loc.textbox);
		m.isDisplayed(loc.calculatebutton);
		m.isDisplayedlink(loc.aboutlink);
		m.isDisplayedlink(loc.termsandconditionlink);
		m.isDisplayedlink(loc.privacylink);
		
		m.isEnabled(loc.textbox);
		m.isEnabled(loc.calculatebutton);
		m.isEnabledlink(loc.aboutlink);
		m.isEnabledlink(loc.termsandconditionlink);
		m.isEnabledlink(loc.privacylink);
	}

	@AfterMethod
	public void closeapp() {
		m.applicationClose();
	}
}
