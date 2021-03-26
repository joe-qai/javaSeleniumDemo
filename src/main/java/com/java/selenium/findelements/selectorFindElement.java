package com.java.selenium.findelements;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class selectorFindElement {
	
	
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get(System.getProperty("user.dir") + "/drivers/gupiao.html");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//option[@value='peach']")).click();
		driver.findElement(By.xpath("//option[@value='banner']")).click();

		WebElement element = driver.findElement(By
				.id("multiple-select-example"));
		// 初始化Select类
		Select sel = new Select(element);
		// 标签属性值
		sel.selectByValue("peach");
		Thread.sleep(2000);
		// 索引选择
		sel.selectByIndex(1);
		Thread.sleep(2000);
		// 选择文本是香蕉
		sel.selectByVisibleText("香蕉");
		// 选择集合
		List<WebElement> selOptions = sel.getAllSelectedOptions();
		// 遍历选择的文本
		for (WebElement el : selOptions) {
			System.out.println(el.getText());
		}
		Thread.sleep(2000);
		// 取消所有
		sel.deselectAll();

		
		// 作为一个异常条件，如果找不到元素，直接返回false抛出异常，中止测试
		
        while(true){
           int index = driver.getPageSource().indexOf("京ICP证030173号");
           if(index != -1){
               break;
           }
           Thread.sleep(1000);
       }
		

		Thread.sleep(2000);
		driver.findElement(By.id("alertbtn")).click();

		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
		alert.accept();
		driver.quit();
	}

}
