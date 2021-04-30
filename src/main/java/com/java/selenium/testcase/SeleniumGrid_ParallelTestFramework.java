package com.java.selenium.testcase;

import java.net.MalformedURLException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SeleniumGrid_ParallelTestFramework extends TestRemoteServer {

	@BeforeClass
	public void beforeClass() throws MalformedURLException {
	}

	@Test
	public void searchFlights() throws Exception {
		System.out.println(driver.getTitle());
		// search.clickFightTab();
		// search.setOriginCity("北京, 中国 (PEK-首都国际机场)");
		// search.setDestinationCity("上海, 中国 (SHA-虹桥国际机场)");
		// search.setDeaprtureDate("2021/05/19");
		// search.clickCalendar();
		// search.setReturnDate("2021/05/22");
		// search.clickCalendar();
		//
		// Thread.sleep(3000);
		// search.clickSearchButton();

	}

	@AfterClass
	public void tearDown() throws Exception {
		search.quit();
	}
}