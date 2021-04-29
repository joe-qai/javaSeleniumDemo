package com.java.selenium.pom.testcase;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.java.selenium.pom.ExtentFactory;
import com.java.selenium.pom.HomePage;
import com.java.selenium.pom.Screenshots;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

/**
 * 
 * TODO:pagefactory模式下报告产出
 *
 * @author Joe-Tester
 * @time 2021年4月28日
 * @file TestPageFactory.java
 */
public class TestPageFactory {

	private WebDriver driver;
	private String baseUrl;
	private String searchTxt;
	ExtentReports report;
	ExtentTest test;
	HomePage hp;

	@BeforeClass
	public void beforeClass() {
		// 目标测试地址
		baseUrl = "https://www.baidu.com";
		searchTxt = "selenium";
		// 初始化报告对象
		report = ExtentFactory.getInstance();
		// 报告中的日志
		test = report.startTest("所以一个测试类，只允许一条测试用例？处分将对象中的类在每个test方法中初始化",
				"这是前置方法");
		// 浏览器驱动
		driver = new ChromeDriver();
		hp = new HomePage(driver, test);
		// test.log(LogStatus.INFO, "Browser started...");
		// Maximize the browser's window
		driver.manage().window().maximize();
		// test.log(LogStatus.INFO, "Browser Maximized...");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(baseUrl);
		// test.log(LogStatus.INFO, "Web Application Opened");
	}

	@Test
	public void test1_validLoginTest() throws Exception {
		hp.searchTxt(searchTxt);
		Thread.sleep(2000);
		boolean result = hp.isSearchTxtPresent(searchTxt);
		Assert.assertTrue(result);
		test.log(LogStatus.PASS, "Verified SearchTxt Success！！！");
	}

	@AfterMethod
	public void tearDown(ITestResult testResult) throws Exception {
		if (testResult.getStatus() == ITestResult.FAILURE) {
			String path = Screenshots.takeScreenshot(driver,
					testResult.getName());
			String imagePath = test.addScreenCapture(path);
			test.log(LogStatus.FAIL, "用例失败截图", imagePath);
		}
		Thread.sleep(1);
		report.endTest(test);
		report.flush();
	}

	@AfterClass
	public void afterClass() {
		driver.quit();
	}
}