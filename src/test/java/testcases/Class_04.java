package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.Locators;
import utilities.ReusableMethods;

public class Class_04 {

	ReusableMethods m = new ReusableMethods();
	Locators loc;

	@BeforeMethod
	@Parameters("browser")
	public void launchapp(@Optional("chrome")String browser) throws Exception {
		m.applicationLaunch(browser);
		loc = PageFactory.initElements(m.driver, Locators.class);

		System.out.println("Application launched successfully");
	}

	@Test(description = "Click on the About link and verify the total number of link is Greater than 5 and print the link name (Use Webdriver Wait/ Assertion)", groups = {
			"regression" })
	public void verifyLinksInAbout() {
		WebDriverWait w = new WebDriverWait(m.driver, Duration.ofSeconds(10));
		
	//	w.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.tagName("a"), 5));
		w.until(ExpectedConditions.elementToBeClickable(loc.aboutlink));
		loc.aboutlink.click();
		int linkcount = loc.link.size();
		Assert.assertTrue(linkcount>5, "Total links count is not greater than 5");
		System.out.println("Total links are:"+ linkcount);
		
		for (WebElement data : loc.link) {
			System.out.println(data.getText());

		}
	}

	@AfterMethod
	public void closeapp() {
		m.applicationClose();
	}
}
