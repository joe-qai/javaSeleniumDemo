package com.java.selenium.testcase;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * 
 * TODO:测试js处理三类弹窗
 *
 * @author Joe-Tester
 * @time 2021年3月23日
 * @file JsArlterTest.java
 */
public class JsArlterTest {
	// 测试类全局变量
	WebDriver driver = null;

	@BeforeClass
	public void bf() {
		// 设置系统执行变量
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");

		// System.setProperty("url", "drivers/PracticePage.html");
		System.setProperty("url", "drivers/testAlert.html");

		driver = new ChromeDriver();
		// 获取系统该变量+拼接本地访问html路径
		driver.get(System.getProperty("user.dir") + "/"
				+ System.getProperty("url"));

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}

	@Test(enabled = true, description = "测试confirm弹窗")
	public void test_confirm() throws InterruptedException {
		// 通过查找元素点击按钮
		driver.findElement(By.id("confirmbtn")).click();
		// switchTo切换alert弹窗
		Alert alert = driver.switchTo().alert();
		// alert.accept();
		Thread.sleep(1000);
		alert.dismiss();
		Thread.sleep(3000);
		alert.dismiss();

	}

	@Test(enabled = true, description = "测试prompt弹窗")
	public void test_prompt() throws InterruptedException {
		driver.findElement(By.id("promptbtn")).click();
		Alert alert = driver.switchTo().alert();
		// alert.accept();
		// 获取弹窗的文本
		System.out.println(alert.getText());
		Thread.sleep(3000);
		alert.sendKeys("输入值");
		alert.accept();
	}

	@Test(enabled = true, description = "测试alert弹窗")
	public void test_alert() throws InterruptedException {
		driver.findElement(By.id("alertbtn")).click();
		Alert alert = driver.switchTo().alert();
		// alert.accept();
		Thread.sleep(3000);
		// alert弹窗没有取消按钮也能取消操作
		alert.dismiss();

	}

	@AfterClass
	public void af() throws InterruptedException {
		Thread.sleep(3000);
		driver.quit();
	}

}
