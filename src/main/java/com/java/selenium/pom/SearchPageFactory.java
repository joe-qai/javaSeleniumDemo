package com.java.selenium.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPageFactory {
	WebDriver driver;

	@FindBy(id = "tab-flight-tab-hp")
	WebElement fightTab;

	@FindBy(id = "flight-type-roundtrip-label")
	WebElement roundTrip;

	@FindBy(id = "flight-type-multi-dest-label")
	WebElement multipleDestination;

	@FindBy(xpath = "//*[@id='gcw-flights-form-hp-flight']/div[3]/div[1]/div/div[1]/label/input")
	WebElement origin;

	@FindBy(xpath = "//*[@id='flight-destination-hp-flight']")
	WebElement destination;

	@FindBy(id = "flight-departing-hp-flight")
	WebElement departure;

	@FindBy(id = "flight-returning-wrapper-hp-flight")
	WebElement returning;

	@FindBy(xpath = "//button/span[@class='icon icon-close']")
	WebElement closeIcon;

	@FindBy(xpath = "//*[@id='gcw-flights-form-hp-flight']/div[8]/label/button")
	WebElement searchButton;

	@FindBy(xpath = "//button[@class='datepicker-close-btn close btn-text']")
	WebElement closeCalIcon;

	public SearchPageFactory(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	/***
	 * Click Fight Tab
	 */
	public void clickFightTab() {
		fightTab.click();
	}

	/***
	 * Click Round Trip
	 */
	public void clickRoundTrip() {
		roundTrip.click();
	}

	/***
	 * Click Multiple Destination
	 */
	public void clickMultipleDestination() {
		multipleDestination.click();
	}

	/***
	 * Click Close Icon
	 */
	public void clickCloseIcon() {
		closeIcon.click();
	}

	/***
	 * Set Origin City
	 * 
	 * @param originCity
	 */
	public void setOriginCity(String originCity) {
		origin.sendKeys(originCity);
	}

	/***
	 * Set Destination City
	 * 
	 * @param destinationCity
	 */
	public void setDestinationCity(String destinationCity) {
		destination.sendKeys(destinationCity);
	}

	/***
	 * Set Departure Date
	 * 
	 * @param departureDate
	 */
	public void setDeaprtureDate(String departureDate) {
		departure.sendKeys(departureDate);
	}

	public void setReturnDate(String returnDate) {
		returning.sendKeys(returnDate);
	}

	/***
	 * Click Search Button
	 */
	public void clickSearchButton() {
		searchButton.click();
	}

	/***
	 * Click Calendar Menu close icon
	 */
	public void clickCalendar() {
		closeCalIcon.click();
	}

	public void quit() {
		driver.quit();
	}
}
