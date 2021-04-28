package com.java.selenium.findElements;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
/**
 * JavascriptExecutor
 *　对于返回值：
 * 1.如果js返回的是html元素，那么方法返回WebElement
 * 2.如果js返回的是小数，方法返回Double
 * 3.如果js返回的是非小数，方法返回Long
 * 4.如果js返回的是布尔，方法返回Boolean
 * 5.如果js返回的是其他，方法返回String
 * 6.如果js返回的是数组，方法返回List<Object>，可以嵌套，Object的值的类型是根据上面5条而定。
 * 7.如果js返回的是map，方法返回Map<String, Object>，Object值类型的定义同上。
 * 8.如果js返回null或没有返回，方法返回null

 * 对于 arg参数：
 * js会用一个“魔法”变量arguments来接收。参数的类型可以是：数字，布尔，字符串，元素（WebElement）以及List<Object>，Object类型为上述类型

 * @ClassName:JavaScriptExecutor.java
 * @author   : Administrator
 * @date     : 2019年4月14日 上午11:40:28
 * 
 */
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class JScriptTest {

	static WebDriver driver;
	static JavascriptExecutor js;

	@BeforeClass
	public static void before() {
		// "webdriver.chrome.driver","drivers/chromedriver.exe"
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");
		driver = new ChromeDriver();
		js = (JavascriptExecutor) driver;

		driver.manage().timeouts().implicitlyWait(4, TimeUnit.SECONDS);
		driver.manage().window().maximize();

	}

	@Test(enabled = false)
	public void test() throws Exception {
		js.executeScript("window.location='http://www.migang.com';");
		WebElement textBox = (WebElement) js
				.executeScript("return document.getElementById('kw');");
		textBox.sendKeys("selenium");
		long height = (long) js.executeScript("return window.innerHeight;");
		long weight = (long) js.executeScript("return window.innerWidth;");
		//
		System.out.println("窗口大小的高：:" + height + "  宽" + weight);
		Thread.sleep(2000);
		// 向下滚动 js.executeScript("window.scrollBy(0,1900);");
		// Thread.sleep(2000);
		// 向上滚动，注意里面的值，也就是纵横坐标 js.executeScript("window.scrollBy(0,-1900);");
		Thread.sleep(2000); // 定位的元素
		WebElement element = driver.findElement(By
				.xpath("//span[contains(text(),'米缸公告')]"));
		Thread.sleep(2000);
		// js滚动到出现元素的位置
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		js.executeScript("window.scrollBy(0,-300);");
		Thread.sleep(4000);
		element.click();
	}

	@Test(enabled = false, description = "通过js执行滚动至可见元素的位置")
	void test_jsScrollIntoView() throws InterruptedException {
		driver.get("https://www.ctrip.com/");
		WebElement element = driver.findElement(By
				.xpath("//span[@idx='domestic']"));
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		Thread.sleep(3000);

	}

	@Test(enabled = false, description = "遇到标签readonly只读属性，需要移除才能操作")
	void test_removeReadonly() {
		js.executeScript("document.getElementById('xxxx').removeAttribute('class') ;");
		WebElement element = driver.findElement(By.id("xxxx"));
		element.clear();
		element.sendKeys("yyyyyy");

	}

	@Test(enabled = false, description = "js执行输入文本")
	void test_jsSendText() {
		js.executeScript("document.getElementById('xxxx').value='xxxxxxxx' ;");

	}

	@Test(enabled = false, description = "js执行修改标签属性")
	void test_jsFixedAttr() {
		// <input type='submit'>
		js.executeScript("document.getElementById('xxxx').type='text' ;");

	}

	@Test(enabled = false, description = "jquery注入")
	void test_jsJQuery() {
		// F12调试consle输入:var element=document.getElementById("xxx");
		// var jquery=document.createElement('script');
		// jquery.type='text/Javascript';
		// jquery.src="https://code.jquery.com/jquery-2.2.4.min.js";
		// element.appendChild(jquery);

		js.executeScript("$('#')");

	}

	@Test(enabled = false, description = "鼠标悬停的两种操作方式尝试")
	public void testMouseHoverActions() throws Exception {
		driver.get(System.getProperty("user.dir") + "/drivers/actions.html");

		// 随便滚动一下
		// js.executeScript("window.scrollBy(0, 600)");
		// Thread.sleep(2000);
		// 按道理，鼠标悬停
		driver.findElement(By.id("mousehover")).click();
		Thread.sleep(1000);
		// 直接点击
		driver.findElement(
				By.xpath("//div[@class='mouse-hover-content']/a[text()='刷新页面']"))
				.click();

		Thread.sleep(2000);
		// 连续演示两种操作场景
		driver.get(System.getProperty("user.dir") + "/drivers/actions.html");
		// 这里的动作是指鼠标停在元素上，即要显示其他元素
		WebElement mainElement = driver.findElement(By.id("mousehover"));
		Actions action = new Actions(driver);
		action.moveToElement(mainElement).perform();
		Thread.sleep(1000);
		WebElement subElement = driver.findElement(By
				.xpath("//div[@class='mouse-hover-content']/a[text()='刷新页面']"));
		action.moveToElement(subElement).click().perform();
	}

	@Test(enabled = false, description = "通过js，直接操作输入框")
	public void test_jsSendKeys() throws Exception {

		js.executeScript("window.location='https://www.baidu.com';");

		// document.getElement只有一个找id是单个元素，其他都是list集合，复数document.getElements
		// WebElement el1 = (WebElement)
		// js.executeScript("return document.getElementById('kw');");
		@SuppressWarnings("unchecked")
		List<WebElement> el1 = (List<WebElement>) js
				.executeScript("return document.getElementsByName('wd');");
		// el1.sendKeys("selenium");

		// js设置文本框的值
		js.executeScript("arguments[0].value='selenium'", el1.get(0));

		// 如果通过js，findElementByClassName找到N多元素，可以通过遍历操作
		// for(WebElement e:el1){
		// e.sendKeys("selenium");
		// }

		Thread.sleep(2000);
		WebElement el2 = (WebElement) js
				.executeScript("return document.getElementById('su');");
		// el2.click();
		// js里面也是可以实现click操作：
		js.executeScript("arguments[0].click();", el2);
	}

	@AfterClass
	public static void afer() throws Exception {

		Thread.sleep(2000);
		driver.quit();
	}
}
