package com.java.selenium.encmethod;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.AbstractWebDriverEventListener;

import com.java.selenium.pom.Screenshots;

public class HandleEventsAbstract extends AbstractWebDriverEventListener {

	// 创建日志对象.class即为反射，获取执行类的方法名
	private static final Logger log = LogManager
			.getLogger(HandleEventsAbstract.class.getName());

	@Override
	public void onException(Throwable arg0, WebDriver driver) {
		// TODO Auto-generated method stub
		SimpleDateFormat format = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
		String dateString = format.format(new Date());
		try {
			log.info("报错的原因：" + arg0.getMessage());
			Screenshots.takeScreenshot(driver, dateString);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void afterFindBy(By by, WebElement element, WebDriver driver) {
		log.info("查找元素的方法和元素:" + by);
	}

	@Override
	public void afterClickOn(WebElement element, WebDriver driver) {
		log.info("之后点击的元素是：" + element);
	}

}