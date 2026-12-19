package pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Locators {

	@FindBy (id="number") public WebElement textbox;
	@FindBy (id="getFactorial") public WebElement calculatebutton;
	@FindBy (xpath="//a[text()='About']") public WebElement aboutlink;
	@FindBy (xpath="//a[text()='Terms and Conditions']") public WebElement termsandconditionlink;
	@FindBy (xpath="//a[text()='Privacy']") public WebElement privacylink;
	@FindBy (id="resultDiv") public WebElement result;
	@FindBy (tagName="a") public List<WebElement> link;
	@FindBy (xpath="//p[text()='Please enter an integer']") public WebElement invaliddata;


	
	
	
	
}
