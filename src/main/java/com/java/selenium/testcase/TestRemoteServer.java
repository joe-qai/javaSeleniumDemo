package com.java.selenium.testcase;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxOptions;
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

		String nodeURL = "http://192.168.2.68:4444/wd/hub";

		WebDriver driver = null;
		DesiredCapabilities caps = new DesiredCapabilities();

		// Platforms
		if (platform.equalsIgnoreCase("Windows")) {
			caps.setPlatform(Platform.WINDOWS);
			System.out.println("我是win");
		}
		if (platform.equalsIgnoreCase("Linux")) {
			caps.setPlatform(Platform.LINUX);
			System.out.println("我是linux");

		}

		// Browsers
		if (browser.equalsIgnoreCase("chrome")) {

			caps = DesiredCapabilities.chrome();
			caps.setBrowserName(browser);

			ChromeOptions chromeOptions = new ChromeOptions();
			// chromeOptions.addArguments("--headless");
			// chromeOptions.addArguments("--no-sandbox");

			caps.setCapability(ChromeOptions.CAPABILITY, chromeOptions);

		}

		if (browser.equalsIgnoreCase("firefox")) {

			caps = DesiredCapabilities.firefox();
			caps.setBrowserName(browser);

			System.setProperty("webdriver.firefox.bin",
					"D:\\Program Files\\Mozilla Firefox\\firefox.exe");
			FirefoxBinary firefoxBinary = new FirefoxBinary();
			firefoxBinary.addCommandLineOptions("--headless");
			firefoxBinary.addCommandLineOptions("/usr/bin/firefox");
			// FirefoxOptions ffOption = new FirefoxOptions();
			// ffOption.setBinary("/usr/bin/firefox");
			// ffOption.addArguments("--headless");
			// ffOption.addArguments("--no-sandbox");
			// caps.setCapability(FirefoxBi, firefoxBinary);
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
