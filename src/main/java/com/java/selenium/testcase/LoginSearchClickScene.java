package com.java.selenium.testcase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.java.selenium.constant.Constants;
import com.java.selenium.encmethod.EncGeneralMethod;
import com.java.selenium.pom.Screenshots;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import com.relevantcodes.extentreports.NetworkMode;

/**
 * 以登录百度，点击搜索selenium webdriver关键信息
 * 
 * @ClassName:LoginSearchClickScene.java
 * @author : Administrator
 */
public class LoginSearchClickScene {

	WebDriver driver;
	Constants cont;
	EncGeneralMethod enc;
	ExtentReports report;
	ExtentTest test;

	// 创建日志对象.class即为反射，获取执行类的方法名
	private static final Logger log = LogManager
			.getLogger(LoginSearchClickScene.class.getName());

	@BeforeTest
	public void setUp() throws Exception {

		Date date = new Date();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");

		report = new ExtentReports(System.getProperty("user.dir")
				+ "\\reports\\logintest_" + df.format(date) + ".html", false,
				NetworkMode.OFFLINE);

		driver = new ChromeDriver();
		// 创建对象，封装查找元素类的，
		enc = new EncGeneralMethod(driver);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		log.info("浏览器最大化，设置隐式等待10s");

	}

	@AfterTest
	public void tearDown(ITestResult testResult) throws Exception {
		if (testResult.getStatus() == ITestResult.FAILURE) {
			String path = Screenshots.takeScreenshot(driver,
					testResult.getName());
			String imagePath = test.addScreenCapture(path);
			test.log(LogStatus.FAIL, "用例失败截图", imagePath);
		}
		Thread.sleep(2);
		log.debug("等待2s关闭浏览器");
		driver.quit();
		report.endTest(test);
		report.flush();
	}

	@SuppressWarnings("static-access")
	@Test
	public void test2() throws Exception {

		test = report.startTest("用例名称");
		
		driver.get(cont.baiduUrl);
		Thread.sleep(1000);
		enc.getElement("//div[@id='u1']/a", "xpath").click();
		log.warn("点击登录");
		Thread.sleep(1000);
		enc.getElement("TANGRAM__PSP_11__footerULoginBtn", "id").click();
		log.info("点击弹窗的用户名登录");
		WebElement element = enc.getElement("TANGRAM__PSP_11__userName", "id");
		element.clear();
		Thread.sleep(1000);
		element.sendKeys(cont.username);
		log.info("输入用户名");
		WebElement el = enc.getElement("TANGRAM__PSP_11__password", "id");
		el.clear();
		Thread.sleep(1000);
		el.sendKeys(cont.passwd);
		log.info("输入密码");
		Thread.sleep(1000);
		enc.getElement("TANGRAM__PSP_11__submit", "id").click();
		log.info("点击登录按钮");
		Thread.sleep(2000);
		enc.getElement("TANGRAM__PSP_4__closeBtn", "id").click();
		log.info("关闭弹窗");
		enc.getElement("kw", "id").sendKeys("selenium webdriver");
		log.info("input文本框输入搜索关键字");
		enc.getElement("su", "id").click();
		log.info("点击百度一下按钮");
		Assert.assertEquals("ddd", "我找到你了");
	}

	// @Test
	// public void test() throws Exception {
	// driver.get(Constants.baiduUrl);
	// Thread.sleep(1000);
	// //
	// 打开百度之后，定位登录元素，相同的条件出现了两次，className和Name方法都不好准确定位，只能是采用xpath或者cssSelector，这里我采用javascriptexecutor，
	// // JavascriptExecutor js = (JavascriptExecutor) driver;
	// // List<WebElement> els = (List<WebElement>)
	// js.executeScript("return document.getElementsByName('tj_login');");
	// // js.executeScript("arguments[0].click();", els.get(0));
	// driver.findElement(By.xpath("//div[@id='u1']//parent::a[@class='lb']")).click();
	// System.out.println("点击登录");
	// Thread.sleep(1000);
	// driver.findElement(By.id("TANGRAM__PSP_10__footerULoginBtn")).click();
	// System.out.println("点击弹窗的用户名登录");
	// WebElement element = driver.findElement(By
	// .id("TANGRAM__PSP_10__userName"));
	// element.clear();
	// Thread.sleep(1000);
	// element.sendKeys(Constants.username);
	// System.out.println("输入用户名");
	// WebElement el = driver.findElement(By.id("TANGRAM__PSP_10__password"));
	// el.clear();
	// Thread.sleep(1000);
	// el.sendKeys(Constants.passwd);
	// System.out.println("输入密码");
	// Thread.sleep(1000);
	// driver.findElement(By.id("TANGRAM__PSP_10__submit")).click();
	// System.out.println("点击登录按钮");
	// Thread.sleep(2000);
	// driver.findElement(By.id("TANGRAM__39__header_a")).click();
	// System.out.println("关闭弹窗");
	// driver.findElement(By.id("kw")).sendKeys("selenium webdriver");
	// System.out.println("input文本框输入搜索关键字");
	// driver.findElement(By.id("su")).click();
	// System.out.println("点击百度一下按钮");
	// }
}
