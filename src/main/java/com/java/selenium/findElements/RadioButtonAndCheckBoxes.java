package com.java.selenium.findElements;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.java.selenium.constant.Constants;

/*
 *
 * @ClassName:RadioButtonAndCheckBoxes.java
 * @author   : Administrator
 * @date     : 2019年4月10日 下午3:48:40
 * 
 */
public class RadioButtonAndCheckBoxes {

	WebDriver driver;
	Constants cont;

	@BeforeTest
	public void init() throws Exception {
		// 设置启动浏览器驱动参数， 没有为什么，设置系统变量在实例初始化之前
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");
		driver = new ChromeDriver();
		// cont = new Constants();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	}

	/**
	 * 下拉选框
	 * 
	 * @throws InterruptedException
	 */
	@Test(enabled = false)
	void test_select() throws InterruptedException {
		driver.get(System.getProperty("user.dir") + "/drivers/select.html");
		WebElement element = driver.findElement(By.id("fruitselect"));
		Select select = new Select(element);
		Thread.sleep(2000);
		select.selectByIndex(2);
		Thread.sleep(2000);
		select.selectByValue("orange");
		Thread.sleep(2000);
		select.selectByVisibleText("苹果");
		List<WebElement> options = select.getOptions();
		for (WebElement option : options) {
			System.out.println("输出单选值：" + option.getText());
		}

	}

	/**
	 * 复选框
	 */
	@Test
	void test_checkbox() {
		driver.get(System.getProperty("user.dir") + "/drivers/checkbox.html");
		// 找出所有复选框元素
		List<WebElement> elements = driver.findElements(By
				.xpath("//input[@type='checkbox' and @name='fruit']"));
		// 遍历复选框元素
		for (WebElement ele : elements) {
			// 判断是否已选择
			if (ele.isSelected()) {
				System.out.println(ele.getAttribute("value") + "，是默认选择的");
			} else {
				ele.click();
				System.out.println(ele.getAttribute("value") + ",是否选中："
						+ ele.isSelected());
			}
		}

	}

	/**
	 * 单选操作
	 * 
	 * @throws Exception
	 */
	@Test(enabled = false)
	public void test() throws Exception {
		driver.get(System.getProperty("user.dir")
				+ "/drivers/PracticePage.html");
		// 单选按钮的单个元素操作
		WebElement e1 = driver.findElement(By.id("bmwradio"));
		e1.click();

		// 单选按钮的单个元素操作,以最后的操作为最终选择
		WebElement e2 = driver.findElement(By.id("benzradio"));
		e2.click();

		// 单选按钮的单个元素操作
		// WebElement E1 = driver.findElement(By.id("bmwcheck"));
		// E1.click();

		// 复选框按钮的单个元素操作，最后选择的所有
		// WebElement E2 = driver.findElement(By.id("benzcheck"));
		// E2.click();

		// 多个元素放在集合里，
		// input里面的通用属性；注意，如果同一个页面都有同一个type属性，那么会把所有匹配的复选按钮放在同一个集合里，建议使用多个属性来定位：
		// input[contains(@type,'checkbox')and contains(@name,'cars')]
		List<WebElement> els = driver.findElements(By
				.xpath("//input[@type='checkbox']"));
		// 操作集合里的元素
		for (WebElement e : els) {
			System.out.println("元素是否被选中:" + e.isSelected());
			// 加入一行条件，获取元素的相关属性，包含某个字符串
			if (e.getAttribute("value").contains("bmw")) {
				e.click();
				break;
			}
			// 判断元素是否选中

		}

		// boolean isCheck = false;
		// for (int i = 0; i < els.size(); i++) {
		// isCheck = els.get(i).isSelected();
		// if (!isCheck) {
		// els.get(i).click();
		// System.out.println("元素是否被选中:" + els.get(i).isSelected());
		// }
		// }
	}

	@AfterTest
	public void end() throws Exception {

		Thread.sleep(2000);
		driver.quit();
	}

}
