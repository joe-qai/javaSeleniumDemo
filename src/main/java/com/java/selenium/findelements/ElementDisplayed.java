package com.java.selenium.findelements;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*
 * 隐藏元素的操作方法
 * @ClassName:ElementDisplayed.java
 * @author   : Administrator
 * @date     : 2019年4月10日 下午5:30:32
 * 
 */
public class ElementDisplayed {

	static WebDriver driver;

	@BeforeClass
	public static void init() throws Exception {
		// 设置启动浏览器驱动参数， 没有为什么，设置系统变量在实例初始化之前
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.get(System.getProperty("user.dir")
				+ "/drivers/PracticePage.html");
	}

	@Test
	public void test_display() throws InterruptedException {

		WebElement el = driver.findElement(By.id("displayed-text"));
		
		System.out.println("判断输入框是否显示：" + el.isDisplayed());
		if (el.isDisplayed()) {
			el.sendKeys("displayed");
			System.out.println("点击隐藏按钮，元素被隐藏");
			driver.findElement(By.id("hide-textbox")).click();
		}
		Thread.sleep(3000);
		
		WebElement ele = driver.findElement(By.id("displayed-text"));
		// 因为知道上面的操作是默认显示，并且输入值，if判断为true表示显示，然后输入文本内容并点击隐藏
		if (!ele.isDisplayed()) {
			// 如果是隐藏的，下面操作显示并输入内容
			driver.findElement(By.id("show-textbox")).click();
			System.out.println("点击显示按钮，元素被显示");
			ele.sendKeys("+再次打开");
		}
		Thread.sleep(3000);
		// 然后再次隐藏
		driver.findElement(By.id("hide-textbox")).click();

	}

	@AfterClass
	public static void end() throws Exception {

		Thread.sleep(2000);
		driver.quit();
	}

}
