package com.crm.POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPom {

	
	public DashboardPom(WebElement driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//img[@alt='client brand banner']")
	private WebElement orangeLogo;
	
	
	@FindBy(xpath = "//img[@class=\"oxd-userdropdown-img\"]") 
	private WebElement myInfoButton;
	
	
	@FindBy(xpath = "//button[text()=' Upgrade']") 
	private WebElement upgradeButton;
	
	@FindBy(xpath = "//button[@role='none']") 
	private WebElement slideButton;
	
	
	@FindBy(xpath = "//input[@class=\"oxd-input oxd-input--active\"]")
	private WebElement searchTextField;
	
	
	
	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pimButoon;
	
	
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminButoon;
	
	@FindBy(xpath = "//span[text()='Time']") 
	private WebElement timeButoon;
	
	@FindBy(xpath = "Leave")
	private WebElement leaveButton;
	
	@FindBy(xpath = "//span[text()='Recruitment']")
	private WebElement recruitmentButton;
	
	public void orangeButtonClick() {
		orangeLogo.click();
	}
	public void clickMyInfoButton() {
		myInfoButton.click();
	}
	public void clickUpgradeButton() {
		upgradeButton.click();
	}
	public void clicSlideButton() {
		slideButton.click();
	}
	public void clickSearchTextField(String text) {
		searchTextField.sendKeys(text);
	}
	public void clickOnimButoon() {
		pimButoon.click();
	}
	public void clickAdminButoon() {
		adminButoon.click();
	}
	public void clickOnTimeButoon() {
		timeButoon.click();
	}
	public void clickOnLeaveButton() {
		leaveButton.click();
	}
	public void clickRecruitmentButton() {
		recruitmentButton.click();
	}
}
