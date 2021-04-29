package com.java.selenium.testcase;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.java.selenium.pom.SearchPageFactory;

public class TestRemoteServer {

	protected WebDriver driver;
	protected SearchPageFactory search;

	@Parameters({ "platform", "browser", "version", "url" })
	@BeforeClass(alwaysRun = true)
	public void setup(String platform, String browser, String version,
			String url) throws MalformedURLException {
		driver = getDriverInstance(platform, browser, version, url);
		search = PageFactory.initElements(driver, SearchPageFactory.class);
	}

	public static WebDriver getDriverInstance(String platform, String browser,
			String version, String url) throws MalformedURLException {
		String nodeURL = "http://192.168.2.103:4444/wd/hub";

		WebDriver driver = null;
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--headless");
		chromeOptions.addArguments("--no-sandbox");

		DesiredCapabilities caps = new DesiredCapabilities();

		// Platforms
		if (platform.equalsIgnoreCase("Windows")) {
			caps.setPlatform(Platform.WINDOWS);
		}
		if (platform.equalsIgnoreCase("Linux")) {
			caps.setPlatform(Platform.LINUX);
		}

		// Browsers
		if (browser.equalsIgnoreCase("chrome")) {
			// ChromeOptions options = new ChromeOptions();
			// options.addArguments("headless");
			caps.setBrowserName(browser);
			// caps = DesiredCapabilities.chrome();
			caps.setCapability(ChromeOptions.CAPABILITY, chromeOptions);
		}
		if (browser.equalsIgnoreCase("firefox")) {
			caps = DesiredCapabilities.firefox();
		}
		// Version
		caps.setVersion(version);

		driver = new RemoteWebDriver(new URL(nodeURL), caps);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(url);
		return driver;
	}

	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}
