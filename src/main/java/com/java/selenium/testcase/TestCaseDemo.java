package com.java.selenium.testcase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.java.selenium.encmethod.HandleEventsAbstract;
import com.java.selenium.extenreports.MyExtentTestNgListener;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import com.relevantcodes.extentreports.NetworkMode;

/*
 *
 * @ClassName:TestCaseDemo.java
 * @author   : Administrator
 * @date     : 2019年4月10日 下午6:38:16
 * 
 */
//@Listeners(TestNGReporterListener.class)
public class TestCaseDemo {

	WebDriver eDriver;
	ChromeDriver driver;
	ExtentReports report;
	ExtentTest test;
	HandleEventsAbstract he;

	@BeforeMethod
	public void init() throws Exception {
		// 设置启动浏览器驱动参数,设置系统变量需要在实例初始化之前，如果是环境变量，需要添加到C:\Windows\System32路径下
		// System.setProperty("webdriver.chrome.driver","drivers/chromedriver.exe");
		// 创建报告对象，ExtentReports类提供了多种初始化接口，有点像方法重载，同名不同参数。
		// 第一个参数是报告路径，建议不要生成到指定目录，而是根据工程目录结构创建目录，第二参数是replaceExisting:true?false,true即为覆盖，第三个参数NetworkMode使用css/js样式，offline是离线，online是在线

		// 获取当前执行时间，生成报告文件
		Date date = new Date();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd-hh-mm");
		report = new ExtentReports(System.getProperty("user.dir")
				+ "\\reports\\logintest_" + df.format(date) + ".html", false,
				NetworkMode.OFFLINE);

		// 初始化浏览器驱动对象
		driver = new ChromeDriver();
		MyExtentTestNgListener.driver = driver;
		// driver = new EventFiringWebDriver(eDriver);
		// he = new HandleEventsAbstract();
		//
		// driver.register(he);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	}

	@Test
	public void testMethod() {
		test = report.startTest("百度搜索结果检查1");
		// test.log(LogStatus.INFO,"记录操作日志信息");
		test.log(LogStatus.INFO, "HTML",
				"Usage:<span style='front-weight:bold;'>BOLD TEXT</span>");

		test.log(LogStatus.INFO, "Browser started...");
		driver.get("http://www.baidu.com");
		// boolean result = enc.verifyElementIsPresent("wd", "name");
		test.log(LogStatus.INFO, "查找页面元素结果：");
		driver.findElement(By.name("wd")).sendKeys("我找到你了");
		test.log(LogStatus.INFO, "点击搜索");
		driver.findElement(By.id("su")).click();
		String text = driver.getTitle();
		Assert.assertEquals(text, "我找到你了");
	}

	@Test(enabled = false)
	public void testMethod2() {
		test = report.startTest("百度搜索结果检查2");
		// test.log(LogStatus.INFO,"记录操作日志信息");
		test.log(LogStatus.INFO, "HTML",
				"Usage:<span style='front-weight:bold;'>BOLD TEXT</span>");

		test.log(LogStatus.INFO, "Browser started...");
		driver.get("http://www.baidu.com");
		// boolean result = enc.verifyElementIsPresent("wd", "name");
		test.log(LogStatus.INFO, "查找页面元素结果：");
		driver.findElement(By.name("wd")).sendKeys("我找到你了");
		test.log(LogStatus.INFO, "点击搜索");
		driver.findElement(By.id("su")).click();
		String text = driver.getTitle();
		Assert.assertEquals(text, "我找到你了");
	}

	/**
	 * testResult 是testng框架的，监听@Test用例执行断言结果 每次用例执行，刷新报告
	 * 
	 * @param testResult
	 * @throws Exception
	 */
	@AfterMethod
	public void tearDown(ITestResult testResult) throws Exception {
		// driver.unregister(he);
		// if (testResult.getStatus() == ITestResult.FAILURE) {
		// String path = Screenshots.takeScreenshot(driver,
		// testResult.getName());
		// String imagePath = test.addScreenCapture(path);
		// test.log(LogStatus.FAIL, "用例失败截图", imagePath);
		// }
		Thread.sleep(1);
		driver.quit();
		// report.endTest(test);
		// report.flush();
	}
}