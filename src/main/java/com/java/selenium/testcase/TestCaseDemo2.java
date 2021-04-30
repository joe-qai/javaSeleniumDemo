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

import com.java.selenium.extenreports.MyExtentTestNgListener;

/*
 *
 * @ClassName:TestCaseDemo.java
 * @author   : Administrator
 * @date     : 2019年4月10日 下午6:38:16
 * 
 */
//@Listeners(TestNGReporterListener.class)
public class TestCaseDemo2 {

	WebDriver driver;

	@BeforeMethod
	public void init() throws Exception {

		// 初始化浏览器驱动对象
		driver = new ChromeDriver();
		MyExtentTestNgListener.driver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	}

	@Test
	public void testMethod() {
		driver.get("http://www.baidu.com");
		// boolean result = enc.verifyElementIsPresent("wd", "name");
		driver.findElement(By.name("wd")).sendKeys("我找到你了");
		driver.findElement(By.id("su")).click();
		String text = driver.getTitle();
		Assert.assertEquals(text, "我找到你了");
	}

	@AfterMethod
	public void tearDown(ITestResult testResult) throws Exception {
		Thread.sleep(1);
		driver.quit();
	}
}