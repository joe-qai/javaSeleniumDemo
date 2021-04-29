package com.java.selenium.testcase;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.java.selenium.pom.SearchPageFactory;

public class SeleniumGridParalleTest {
	private WebDriver driver;
	private String baseUrl;
	private String nodeURL;
	SearchPageFactory searchPage;

	@BeforeClass
	public void beforeClass() throws MalformedURLException {

		baseUrl = "https://www.expedia-cn.com/";
		// 可以是hub主机也可以是node，node节点只不需要hub分发
		nodeURL = "http://192.168.2.103:4444/wd/hub";

		ChromeOptions chromeOptions = new ChromeOptions();

		// 加入无头模式和权限root
		chromeOptions.addArguments("--headless");
		chromeOptions.addArguments("--no-sandbox");

		DesiredCapabilities cap = DesiredCapabilities.chrome();

		// 根据配置，hub分发任务
		cap.setBrowserName("chrome");
		cap.setVersion("90.0.4430.93");
		cap.setPlatform(Platform.LINUX);

		cap.setCapability(ChromeOptions.CAPABILITY, chromeOptions);

		driver = new RemoteWebDriver(new URL(nodeURL), cap);

		// 封装的页面对象类
		searchPage = new SearchPageFactory(driver);

		// 窗口最大化
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(baseUrl);

	}

	@Test
	public void test1() throws Exception {
		System.out.println("圣兽使");

		Thread.sleep(1000);
		System.out.println("圣兽使1");

	}

	@AfterClass
	public void afterClass() throws InterruptedException {
		Thread.sleep(3000);
		System.out.println("圣兽使2");
		driver.quit();
	}

	@Test(enabled = false)
	public void test() throws Exception {
		System.out.println("圣兽使");
		searchPage.clickFightTab();
		searchPage.setOriginCity("北京, 中国 (PEK-首都国际机场)");
		searchPage.setDestinationCity("上海, 中国 (SHA-虹桥国际机场)");
		searchPage.setDeaprtureDate("2021/05/19");
		searchPage.clickCalendar();
		searchPage.setReturnDate("2021/05/22");
		searchPage.clickCalendar();

		Thread.sleep(3000);
		searchPage.clickSearchButton();

	}

}
