package com.java.selenium.testcase;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.java.selenium.pom.SearchPage;

public class TestNG_TestSuite {
	private WebDriver driver;
	private String baseUrl;

	// private static final Logger log =
	// LogManager.getLogger(TestNG_TestSuite.class.getName());

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		baseUrl = "https://www.expedia-cn.com/";

		// Maximize the browser's window
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(baseUrl);
	}

	@Test
	public void fillBasicInfo() throws Exception {
		SearchPage.navigateToFlightsTab(driver);
		SearchPage.fillOriginTextBox(driver, "New York");
		SearchPage.fillDestinationTextBox(driver, "Chicago");
		SearchPage.fillDepartureDateTextBox(driver, "7/25/2018");
		SearchPage.fillReturnDateTextBox(driver, "7/31/2018");
	}

	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}
