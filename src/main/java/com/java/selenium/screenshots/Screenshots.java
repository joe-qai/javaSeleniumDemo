package com.java.selenium.screenshots;

import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

/*
 *
 * @ClassName:Screenshots.java
 * @author   : Administrator
 * @date     : 2019年4月14日 下午3:39:59
 * 
 */
public class Screenshots {

	static WebDriver driver;
	static JavascriptExecutor js;
	static ExtentTest test;
	static ExtentReports report;

	@BeforeMethod
	public static void before() {
		
		report = new ExtentReports(System.getProperty("user.dir") + "/reports/reports.html");
		
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");
		driver = new ChromeDriver();
		test = report.startTest("Verify if login successfully");
		js = (JavascriptExecutor) driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
	}

	@Test
	public void test() {
		js.executeScript("window.location='https://www.baidu.com';");

		@SuppressWarnings("unchecked")
		List<WebElement> els = (List<WebElement>) js
				.executeScript("return document.getElementsByName('tj_login');");

		js.executeScript("arguments[0].click();", els.get(0));

		js.executeScript("arguments[0].click();", driver.findElement(By
				.cssSelector("p.tang-pass-footerBarULogin.pass-link")));
		System.out.println("点击用户名登录");

		js.executeScript("arguments[0].value='test_login';", driver
				.findElement(By.cssSelector("input#TANGRAM__PSP_10__userName")));
		System.out.println("输入用户名");
		js.executeScript("arguments[0].click();", driver.findElement(By
				.cssSelector("input#TANGRAM__PSP_10__submit")));
		System.out.println("点击登录");
	}

	/**
	 * 获取随机字符串作为文件名的长度
	 * 
	 * @param length
	 * @return
	 */
	public static String getRandomString(int length) {

		StringBuilder sb = new StringBuilder();
		String characters = "1234567890qwertyuioplkjhgfdsazxcvbnmPOIUYTREWQASDFGHJKLMNBVCXZ";

		for (int i = 0; i < length; i++) {
			int index = (int) (Math.random() * characters.length());
			sb.append(index);
		}

		return sb.toString();

	}

	/**
	 * 
	 * @throws Exception
	 */
	@AfterMethod
	public static void after(ITestResult testResult) throws Exception {
		Thread.sleep(2000);

		if (testResult.getStatus() == ITestResult.FAILURE) {
			System.out.println("执行失败才截图");
			String fileName = getRandomString(10) + ".png";
			String directory = System.getProperty("user.dir") + "/images/";
			File sourcefile = ((TakesScreenshot) driver)
					.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(sourcefile, new File(directory + fileName));
			test.log(LogStatus.FAIL, "Verified Login failed", directory
					+ fileName);
		}
		driver.quit();
		report.endTest(test);
		report.flush();

	}

}
