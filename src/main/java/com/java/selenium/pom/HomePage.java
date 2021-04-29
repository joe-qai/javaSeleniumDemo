package com.java.selenium.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class HomePage {
	WebDriver driver = null;
	ExtentTest test;

	public HomePage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		this.test = test;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "kw")
	@CacheLookup
	WebElement searchBox;

	@FindBy(id = "su")
	@CacheLookup
	WebElement searchBtn;

	public void enterSearchTextBox(String searchTxt) {
		searchBox.sendKeys(searchTxt);
		test.log(LogStatus.INFO, "Enter searchTxt");
	}

	public void clickSearchBtn() {
		searchBtn.click();
		test.log(LogStatus.INFO, "Click Button");
	}

	public boolean isSearchTxtPresent(String searchTxt) {
		String title = driver.getTitle();
		if (title.contains(searchTxt)) {
			test.log(LogStatus.INFO, "Assert Success!!!");
			return true;
		}
		test.log(LogStatus.INFO, "Assert Failture!!!");
		return false;
	}

	public void searchTxt(String searchTxt) {
		enterSearchTextBox(searchTxt);
		clickSearchBtn();
		test.log(LogStatus.INFO, "Complate Search...");
	}
}
