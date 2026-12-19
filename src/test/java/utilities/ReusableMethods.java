package utilities;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class ReusableMethods {
	public WebDriver driver;

	@BeforeMethod
	@Parameters("browser")
	public void applicationLaunch(@Optional("chrome")String browser) throws Exception {
		ConfigReader config = new ConfigReader();

	//	String browser = config.getBrowser();
		String url = config.getURL();
		
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver",
		            "C:\\Jars\\msedgedriver.exe");
			driver = new EdgeDriver();
		}
		driver.get(url);

		driver.manage().window().maximize();
		Thread.sleep(1000);
	}

	public void applicationClose() {
		driver.close();
	}

	public void isDisplayed(WebElement locator) {
		 Assert.assertTrue(locator.isDisplayed(),"Element is not displayed");
	}

	public void isDisplayedlink(WebElement  locator) {
		Assert.assertTrue(locator.isDisplayed(),"Element is not displayed");
	}

	public void isEnabled(WebElement  locator) {
		Assert.assertTrue(locator.isEnabled(),"Element is not enabled");
	}

	public void isEnabledlink(WebElement  locator) {
		Assert.assertTrue(locator.isEnabled(),"Element is not enabled");
	}

	public void appTitle(String titletext) {
		String title = driver.getTitle();
		Assert.assertTrue(title.contains(titletext),"Application Title does not contain");
	}

	public void appUrl(String appurl) {
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains(appurl),"Application URL does not contain");
	}
}
