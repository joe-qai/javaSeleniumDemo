package com.java.selenium.dataproviders;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.java.selenium.utils.ExcelUtility;

public class UsingExcel {
	private WebDriver driver;

	@BeforeClass
	public void setUp() throws Exception {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("http://www.baidu.com");
		
		ExcelUtility.setExcelFile(System.getProperty("user.dir")
				+ "\\src\\test\\resources\\ExcelData.xlsx", "LoginTests");
	}

	@DataProvider(name = "loginData")
	public Object[][] dataProvider() {
		Object[][] testData = ExcelUtility.getTestData("Invalid_Login");
		return testData;
	}

	@Test(dataProvider = "loginData")
	public void testUsingExcel(String str1, String expected) throws Exception {
		
		driver.findElement(By.id("kw")).sendKeys(str1);
		driver.findElement(By.id("su")).click();
		Thread.sleep(1000);
		String text = driver.getTitle();
		boolean actual = text.contains(expected);
		
		Assert.assertTrue(actual);
	}

	@AfterClass
	public void tearDown() throws Exception {
		driver.quit();
	}
}