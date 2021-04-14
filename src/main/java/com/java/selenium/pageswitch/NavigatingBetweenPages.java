package com.java.selenium.pageswitch;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.java.selenium.constant.Constants;

/**
 * 
 * TODO:切换窗口
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file NavigatingBetweenPages.java
 */
public class NavigatingBetweenPages {
	// 全局使用对象
	WebDriver driver;
	Constants cont;

	@BeforeTest
	public void init() throws Exception {
		// 设置启动浏览器驱动参数， 没有为什么，设置系统变量在实例初始化之前
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");
		driver = new ChromeDriver();
		cont = new Constants();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	}

	@Test(enabled = false, description = "测试浏览器窗口页面切换")
	void test_switch_pages() throws Exception {
		// 打开雅虎网站
		driver.get(Constants.musicUrl);
		// gettitle 是一个String的返回类型，可以使用String 类型的变量接收：String
		// title=driver.getTitle()
		System.out.println("获取【当前】打开web页面的title：" + driver.getTitle());
		String currenturl = driver.getCurrentUrl();
		System.out.println("获取【当前】打开web页面的url：" + currenturl);
		Thread.sleep(2000);

		// 当前窗口跳转到其他网址页面；navigate.to和get这里展现是一致的效果
		driver.navigate().to(Constants.baiduUrl);
		System.out.println("获取【跳转】打开web页面的title：" + driver.getTitle());
		currenturl = driver.getCurrentUrl();
		System.out.println("获取【跳转】打开web页面的url1：" + currenturl);
		Thread.sleep(2000);
		// 那么操作浏览器前进后退就只有navigate才有的方法
		driver.navigate().back();
		System.out.println("获取【后退】打开web页面的title：" + driver.getTitle());
		currenturl = driver.getCurrentUrl();
		System.out.println("获取【后退】上一页的web页面url：" + currenturl);
		Thread.sleep(2000);

		// 向前应该跳转的是百度页面
		driver.navigate().forward();
		System.out.println("获取【向前】打开web页面的title：" + driver.getTitle());
		currenturl = driver.getCurrentUrl();
		System.out.println("获取【向前】下一页打开的web页面url：" + currenturl);
		Thread.sleep(2000);

		// 刷新当前页面;
		System.out.println("刷新操作");
		driver.navigate().refresh();
		Thread.sleep(2000);
		// 同样get重新打开web页面仍是刷新，而不是另外的浏览器窗口页面
		System.out.println("当前get相当于刷新，而不是重新打开url");
		driver.get(currenturl);

	}

	@SuppressWarnings("static-access")
	@Test(enabled = true, description = "获取页面源码")
	public void test_pageSource() {
		// 打开雅虎网站
		driver.get(cont.baiduUrl);
		System.out.println("获取页面源码：" + driver.getPageSource());

	}

	@SuppressWarnings("static-access")
	@Test(enabled = false, description = "获取标签属性的值")
	public void test_getAtrribute() {
		// 打开雅虎网站
		driver.get(cont.yahooUrl);
		// 通过定位页面元素，获取该标签的其他属性值
		String aText = driver.findElement(By.id("uh-signin")).getText();
		System.out.println("通过元素id获取元素上面的文本：" + aText);
		String valueText = driver.findElement(By.id("uh-signin")).getAttribute(
				"class");
		System.out.println("获取元素上属性的值：" + valueText);
		// getpagesource 获取页面的源码，string类型
		// System.out.println("获取当前页面的源码：" + driver.getPageSource());

	}

	@AfterTest
	public void end() throws Exception {
		Thread.sleep(2000);
		driver.quit();
	}

}
