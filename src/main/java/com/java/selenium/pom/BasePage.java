package com.java.selenium.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
	// 这是一个全局的driver，其他页面对象会继承该类的所有属性和方法
	public WebDriver driver;

	/*
	 * 构造方法：super()和this()类似,区别是，super()从子类中调用父类的构造方法，this()在同一类内调用其它方法
	 */
	public BasePage(WebDriver driver) {
		this.driver = driver;
	}

	/**
	 * 获取页面元素 如果不声明上面带driver的构造函数，必须每次调用都需要传一个driver实例
	 * 
	 * @param locator
	 * @return
	 */
	public WebElement getElement(By locator) {
		WebElement element = null;
		try {
			element = this.driver.findElement(locator);
		} catch (NoSuchElementException e) {
			System.out.println("元素不存在！");
		}
		return element;
	}
}