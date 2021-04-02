package com.java.selenium.pageswitch;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.chrome.ChromeDriver;

public class TurnOutCookie {

	public static void main(String[] args) throws InterruptedException {

// 测试url
String testUrl = "https://uat.operation-center.ieltsbro.com/home";

System.setProperty("webdriver.chrome.driver",
		"drivers/chromedriver.exe");
// 初始化浏览器驱动对象
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

driver.get(testUrl);
// 首要删除cookie
driver.manage().deleteAllCookies();
// 然后再将抓包的关键cookie信息添加
Options options = driver.manage();
Cookie c1 = new Cookie("Admin-Token",
		"0564cec30f174cd7a24e1e518ec5f1b7");
Cookie c2 = new Cookie("JSESSIONID", "62DA692390F8DDCB87202A6402CF9F1C");
options.addCookie(c1);
options.addCookie(c2);
// 重新刷新页面
driver.navigate().refresh();
// 元素需要等待加载出来
Thread.sleep(1000);
driver.findElement(By.xpath("//li[contains(text(),'累计用户')]")).click();
// 等待查看效果
Thread.sleep(3000);
driver.quit();

	}

}
