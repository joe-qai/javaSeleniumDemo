package com.java.selenium.findElements;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.java.selenium.constant.Constants;

/**
 * 
 * TODO:自动完成文本框输入
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file Autocomplete.java
 */
public class Autocomplete {
	static WebDriver driver;
	static Constants cont;
	static JavascriptExecutor js;

	@BeforeClass
	public static void before() {
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");
		driver = new ChromeDriver();
		js = (JavascriptExecutor) driver;
		cont = new Constants();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();

	}

	@Test(enabled = true)
	void test_findElementById() {
		// 浏览器consle输入命令打开百度网址
		js.executeScript("window.location='https://www.baidu.com' ; ");
		// 通过执行js获取元素，需要强制缓存对象为WebElement类
		WebElement inputBox = (WebElement) js
				.executeScript("return document.getElementById('kw');");
		inputBox.sendKeys("javascriptExecute");

	}

	@Test(enabled = false)
	void test_getWindowsSize() {
		// 浏览器consle输入命令打开百度网址
		js.executeScript("window.location='https://www.baidu.com' ; ");
		// js返回高
		long height = (long) js.executeScript("return window.innerHeight ;");
		// js返回宽
		long width = (long) js.executeScript("return window.innerWidth ;");

		System.out.println("js获取窗口大小，高：" + height + "，宽：" + width);

		Dimension s = driver.manage().window().getSize();

		System.out.println(s.getHeight() + "高跟宽" + s.getWidth());

	}

	/**
	 * 实际演示的是携程网，输入目的地联想的文本，选择输入， 但是在F12或其他浏览器查找元素的时候，这个框一闪即逝，
	 * 解决方法：F12设置前后断点，单步调试即可让这个元素显示不消失。
	 * 
	 * @throws InterruptedException
	 */
	@Test(enabled = false)
	void test_text_autoComplate() throws InterruptedException {
		driver.get("https://www.ctrip.com");

		String partialText = "北京";
		String actulText = "北京西站，北京";
		// 联想是出来了，但是这个示例的联想框无法通过F12右键定位元素，所幸既然知道目标输入值，就直接键入即可
		driver.findElement(By.id("HD_CityName")).sendKeys(partialText);

		WebElement element = driver
				.findElement(By
						.xpath("//div[starts-with(@id,'address_filterContainer_uid_')]"));
		// 判断是否元素是否显示
		if (element.isDisplayed()) {
			List<WebElement> elements = element.findElements(By
					.cssSelector("div.sug_item>a>span.city"));
			// for (int i = 0; i < elements.size(); i++) {
			// System.out.println(elements.get(i).getText());
			// }

			// 两个if条件选一个测试即可，两种场景实现联想内容的输入框测试
			for (WebElement ele : elements) {
				// 这个是目标值来判断：获取元素的text与目标输入文本保持一致
				if (actulText.equals(ele.getText())) {
					System.out.println("结果选择正确");
					ele.click();
					Thread.sleep(5000);
					break;
				}
				// 这是根据索引随机选择一项文本进行点击
				if (ele.getText().equals(
						elements.get(elements.size() - 2).getText())) {
					System.out.println("结果选择shi :" + ele.getText());
					ele.click();
					Thread.sleep(5000);
					break;
				}
			}
		}

	}

	/**
	 * 文本输入框，选择联想文本
	 * 
	 * @throws Exception
	 */
	@Test(enabled = false)
	public void test() throws Exception {

		// https://expedia-cn.com
		driver.get("https://www.ctrip.com");

		// 酒店入住时间
		WebElement el = driver.findElement(By.cssSelector("input#HD_CheckIn"));
		el.clear();
		el.sendKeys("2021-05-15");
		// 酒店退房时间
		WebElement el2 = driver
				.findElement(By.cssSelector("input#HD_CheckOut"));
		el2.clear();
		el2.sendKeys("2021-05-17");

		// 获取select标签下拉列表的所有选项options
		WebElement el3 = driver.findElement(By.id("J_roomCountList"));
		List<WebElement> els = el3.findElements(By.tagName("option"));
		// 遍历打印所有项
		for (int i = 0; i < els.size(); i++) {
			System.out.println(els.get(i).getText());
		}
		// 选择项点击
		for (WebElement e : els) {
			// 当子元素的文本内容等于元素集合-3，即第七个选项的文本；并点击退出
			if (e.getText().equals(els.get(els.size() - 3).getText())) {
				e.click();
				break;
			}
		}

		Thread.sleep(2000);

		driver.findElement(By.id("HD_Btn")).click();

	}

	/**
	 * 
	 * @throws Exception
	 */
	@SuppressWarnings("static-access")
	@Test(enabled = false, description = "联想选择内容输入文本框")
	public void test1() throws Exception {

		driver.get(cont.expUrl);
		String partialText = "北京";
		// 输入一部分内容，会联想出其他选择项
		driver.findElement(By.id("hotel-destination-hp-hotel")).sendKeys(
				partialText);
		// 找到联想框的元素
		WebElement ele = driver.findElement(By.id("typeaheadDataPlain"));
		// 获取联想框标签下的元素
		List<WebElement> eles = ele.findElements(By.tagName("li"));

		// 遍历输出
		for (int i = 0; i < eles.size(); i++) {
			System.out.println("联想选择项：" + eles.get(i).getText());
		}
		Thread.sleep(2000);
		// 根据索引来选择文本内容输出即可
		for (WebElement el : eles) {
			if (el.getText().equals(eles.get(eles.size() - 2).getText())) {
				el.click();
				Thread.sleep(2000);
				break;
			}
		}

	}

	@AfterClass
	public static void after() {
		driver.quit();
	}

}
