package com.java.selenium.pageswitch;

import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*
 *
 * @ClassName:SwitchFrame.java
 * @author   : Administrator
 * @date     : 2019年4月14日 下午5:08:54
 * 
 */
public class SwitchWindow {
	WebDriver driver;
	JavascriptExecutor js;

	@BeforeClass
	public void setUp() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");
		driver = new ChromeDriver();
		js = (JavascriptExecutor) driver;
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}

	@Test
	public void test_switch_window() throws InterruptedException {

		driver.get("http://www.baidu.com");

		String mainHandle = driver.getWindowHandle();
		System.out.println("当前主窗口：" + mainHandle);

		// 点击百度首页第一条热搜
		driver.findElement(
				By.xpath("//ul[@id='hotsearch-content-wrapper']//span[contains(@class,'c-index-single-hot1')]"))
				.click();
		System.out.println("操作之后的窗口handle：" + driver.getWindowHandle());
		// 为验证是否在当前窗口，再操作一次上面的元素：
		try {
			System.out.println("操作之前的窗口handle：" + driver.getWindowHandle());
			WebElement els = driver
					.findElement(By
							.xpath("//ul[@id='hotsearch-content-wrapper']//span[contains(@class,'c-index-single-hot1')]"));
			els.click();
		} catch (Exception e) {
			System.out.println("根本没报错,不是当前mainHandle："
					+ driver.getWindowHandle());
		} finally {
			System.out.println("操作之后的窗口handle：" + driver.getWindowHandle());
		}
		// 获取所有窗口的handle
		Set<String> handles = driver.getWindowHandles();
		System.out.println("所有窗口的handle" + handles);
		for (String handle : handles) {
			// 遍历：如果与主窗口不一致，则为新窗口并跳转
			if (!handle.equals(mainHandle)) {
				// 可能的情况遍历了两次，切换了两次窗口
				driver.switchTo().window(handle);
				// 获取当前切换窗口的title
				System.out.println("当前新窗口title：" + driver.getTitle());
				System.out.println("当前新窗口handle：" + driver.getWindowHandle());
				// 所以要操作新窗口在循环体内，不要在其他后面；操作完还需要关闭，退出
				driver.close();
				break;

			}
		}
	
//		// 新窗口操作
//		driver.findElement(By.id("kw")).sendKeys("在最新窗口操作");
//		System.out.println("当前新窗口操作：" + driver.getWindowHandle());
//		// 如果没有切换新窗口，可以在上下文管理中操作
//		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		// 切换回主窗口
		driver.switchTo().window(mainHandle);
		System.out.println("回到当前主窗口：" + driver.getWindowHandle());

	}

	@Test(enabled = false)
	public void test() throws Exception {

		// driver.navigate().to(Constants.letskodeitUrl);
		// driver.findElement(By.id("openwindow")).click();
		// driver.switchTo().window("");

		driver.get("https://www.baidu.com");
		// driver.findElement(By.name("tj_login")).click();
		System.out.println("打开浏览器");
		try {
			js.executeScript(
					"arguments[0].click();",
					(WebElement) js
							.executeScript("return document.querySelector('#u1 > a.lb');"));
			String parentHandle = driver.getWindowHandle();

			System.out.println("当前主句柄：" + parentHandle);

			Set<String> handles = driver.getWindowHandles();

			for (String handle : handles) {
				System.out.println(handle);
			}
			System.out.println("点击登录");
		} catch (Exception e) {
			e.printStackTrace();
		}
		// div.pass-login-pop-form

		Thread.sleep(3000);
		// WebElement el =
		// driver.findElement(By.className("pass-login-pop-form"));
		// System.out.println("找到弹窗元素");

		// Alert alert = driver.switchTo().alert();
		// alert.accept();

		Thread.sleep(2000);
		driver.findElement(By.id("TANGRAM__PSP_10__footerULoginBtn")).click();
		System.out.println("点击用户名登录");

	}

	@AfterClass
	public void tearDown() throws Exception {
		Thread.sleep(2000);
		driver.quit();
	}

}
