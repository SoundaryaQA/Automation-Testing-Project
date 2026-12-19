package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Edge {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.edge.driver", "C:\\Jars\\msedgedriver.exe");

		// Launch my chrome browser
		WebDriver driver = new EdgeDriver();

		// launching the application
		driver.get("https://practice.expandtesting.com/dropdown");

		// maximize the application
		driver.manage().window().maximize();
		Thread.sleep(1500);
		}
	}


