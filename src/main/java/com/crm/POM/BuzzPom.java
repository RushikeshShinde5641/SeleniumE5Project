package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BuzzPom {

	public BuzzPom(WebDriver d)
	{
		PageFactory.initElements(d, this);
	}
	
	@FindBy(className = "oxd-buzz-post-input")
	private WebElement whatsInYourMindTextField;
	
	@FindBy(xpath = "//button[normalize-space()='Post']")
	private WebElement postButton;
	
	@FindBy(xpath = "(//button[@class='oxd-glass-button'])[1]")
	private WebElement sharePhotosButton;
	
	@FindBy(xpath = "(//button[@class='oxd-glass-button'])[2]")
	private WebElement shareVideoButton;
	
	@FindBy(xpath = "(//div[@class='orangehrm-post-filters']/button/i)[1]")
	private WebElement mostRecentPostButton;
	
	@FindBy(xpath = "(//div[@class='orangehrm-post-filters']/button/i)[2]")
	private WebElement mostLikedPostButton;
	
	@FindBy(xpath = "(//div[@class='orangehrm-post-filters']/button/i)[3]")
	private WebElement mostCommentedPostButton;
	
	
	public void EnterComment(String comment)
	{
		whatsInYourMindTextField.sendKeys(comment);
	}
	
	public void clickPostButton()
	{
		postButton.click();
	}
	
	public void clickSharePhotosButton()
	{
		sharePhotosButton.click();
	}
	
	public void clickShareVideoButton()
	{
		shareVideoButton.click();
	}
	
	public void clickMostRecentPostButton()
	{
		mostRecentPostButton.click();
	}
	
	public void clickMostLikedPostButton()
	{
		mostLikedPostButton.click();
	}
	
	public void clickMostCommentedPostButton()
	{
		mostCommentedPostButton.click();
	}
	
}




