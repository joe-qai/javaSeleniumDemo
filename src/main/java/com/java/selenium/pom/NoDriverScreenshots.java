package com.java.selenium.pom;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import com.google.common.io.Files;

public class NoDriverScreenshots {

	public static String takeScreenshot(ITestResult itr, WebDriver driver)
			throws IOException {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
		String mDateTime = formatter.format(new Date());

		String fileName = itr.getName() + mDateTime + ".png";

		String directory = System.getProperty("user.dir") + "\\images\\";

		// 如何路径不存在则创建
		File reportDir = new File(directory);
		if (!reportDir.exists() && !reportDir.isDirectory()) {
			reportDir.mkdir();
		}

		File sourceFile = ((TakesScreenshot) driver)
				.getScreenshotAs(OutputType.FILE);
		
		// FileUtils.copyFile(sourceFile, new File(directory + fileName));
		// selenium3 如下，2如上
		Files.copy(sourceFile, new File(directory + fileName));
		String destination = directory + fileName;
		return destination;
	}
}