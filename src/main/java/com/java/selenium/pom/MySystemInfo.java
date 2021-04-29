package com.java.selenium.pom;

import com.vimalselvam.testng.SystemInfo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * @Auther: joe-tester
 * @Date: 2018/6/7 10:54
 * @Description:
 */
public class MySystemInfo implements SystemInfo {

	/**
	 * 继承SystemInfo，重载父类的方法，系统会自动识别
	 */
	@Override
	public Map<String, String> getSystemInfo() {
		// 读取配置文件信息
		Properties properties = new Properties();
		InputStream inputStream = null;
		try {
			inputStream = new FileInputStream(System.getProperty("user.dir")
					+ "/src/main/conf/test/test.properties");
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		Map<String, String> systemInfo = new HashMap<>();
		// 设置系统的变量信息
		try {
			properties.load(inputStream);
			systemInfo.put("Host:", properties.getProperty("host"));
			systemInfo.put("责任人:", properties.getProperty("tester"));
			systemInfo.put("浏览器:", properties.getProperty("dirver"));
			systemInfo.put("Selenium版本:",
					properties.getProperty("selenium.version"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return systemInfo;
	}
}
