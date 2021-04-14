package com.java.selenium.testcase;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import com.relevantcodes.extentreports.NetworkMode;
import com.selenium.myextenreports.Screenshots;

/*
 *
 * @ClassName:TestCaseDemo.java
 * @author   : Administrator
 * @date     : 2019年4月10日 下午6:38:16
 * 
 */
//@Listeners(TestNGReporterListener.class)
public class TestCaseDemo {

	WebDriver driver;
	ExtentReports report;
	ExtentTest test;

	@BeforeMethod
	public void init() throws Exception {
		// 设置启动浏览器驱动参数,设置系统变量需要在实例初始化之前，如果是环境变量，需要添加到C:\Windows\System32路径下
		// System.setProperty("webdriver.chrome.driver","drivers/chromedriver.exe");
		// 创建报告对象，ExtentReports类提供了多种初始化接口，有点像方法重载，同名不同参数。
		// 第一个参数是报告路径，建议不要生成到指定目录，而是根据工程目录结构创建目录，第二参数是replaceExisting:true?false,true即为覆盖，第三个参数NetworkMode使用css/js样式，offline是离线，online是在线
		report = new ExtentReports(System.getProperty("user.dir")
				+ "\\reports\\logintest.html", false, NetworkMode.OFFLINE);
		test = report.startTest("Verify if login successfully");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// test.log(LogStatus.INFO,"记录操作日志信息");
		test.log(LogStatus.INFO, "HTML",
				"Usage:<span style='front-weight:bold;'>BOLD TEXT</span>");
	}

	@Test
	public void testMethod() {
		driver.get("http://www.baidu.com");
		test.log(LogStatus.INFO, "Browser started...");
		// boolean result = enc.verifyElementIsPresent("wd", "name");
		driver.findElement(By.name("wd")).sendKeys("我找到你了");
		test.log(LogStatus.INFO, "查找页面元素结果：");
		driver.findElement(By.id("su")).click();
		test.log(LogStatus.INFO, "点击搜索");
		String text = driver.getTitle();
		Assert.assertEquals(text, "我找到你了");
		// try {
		// enc.getElement("//input[@value='1']", "xpath").click();
		// } catch (Exception e) {
		// e.printStackTrace();
		// }
		// syn.impWaitTime(3);
		// enc.getElement("kw", "id").sendKeys("selenium");

		// enc.expWaitForElement(By.id("kw"), 3).sendKeys("webdriver");
		//
		// enc.elementClickWhenReady(By.id("su"), 3);

		// List<WebElement> el = enc.getElementList("kw", "id");
		// try {
		// List<WebElement> el = enc.getElementList("//input[@value='1']",
		// "xpath");
		// System.out.println("到这异常后，就不再执行后面的语句");
		// for (WebElement e : el) {
		// if (e.isDisplayed() == true) {
		// System.out.println("元素可见则点击操作");
		// e.click();
		// } else {
		// System.out.println("元素不可见则不能执行点击操作");
		// }
		// }
		// } catch (Exception e) {
		// e.printStackTrace();
		// }
	}

	@AfterMethod
	public void tearDown(ITestResult testResult) throws Exception {
		if (testResult.getStatus() == ITestResult.FAILURE) {
			String path = Screenshots.takeScreenshot(driver,
					testResult.getName());
			String imagePath = test.addScreenCapture(path);
			test.log(LogStatus.FAIL, "Verified Login failed", imagePath);
		}
		Thread.sleep(1);
		driver.quit();
		report.endTest(test);
		report.flush();
	}
}