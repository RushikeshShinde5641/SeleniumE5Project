package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DirectoryPom {

	 public DirectoryPom(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }
	 @FindBy(xpath="//span[text()='Directory']")
	  private WebElement Directory;
	 
	 @FindBy(xpath="//span[@class='oxd-topbar-header-breadcrumb']")
	  private WebElement Directory_Nav;
	 
	 @FindBy(xpath="//input[@placeholder='Type for hints...']")
	  private WebElement Emp_Name;
	 
	 @FindBy(xpath="//div[@class='oxd-select-text--after']/i")
	  private WebElement Job_Title_Dropdown;
	 
	 
	 @FindBy(xpath="//div[@class='oxd-select-text--after']/i")
	  private WebElement Location_Dropdown;
	 
	
	 @FindBy(xpath="//button[@type='reset']")
	  private WebElement Reset_Button;
	 
	 @FindBy(xpath="//button[@type='submit']")
	  private WebElement Search_Button;
	 
	 @FindBy(xpath="//button[@title='Help']")
	  private WebElement Help_Button;
	 
	


	 public void Directory() {
	    	Directory.click();
		   }
	 
	 public void Directory_Nav() {
	    	Directory_Nav();
	    }
	 
	    public void Emp_Name(String data) {
	    	Emp_Name.sendKeys(data);
	    }
	    
	    public void Job_Title_Dropdown() {
	    	Job_Title_Dropdown.click();
		    }
	    
	    public void Location_Dropdown() {
	    	Location_Dropdown.click();
		    }
	    
	    public void Reset_Button() {
	    	Reset_Button.click();
		    }
	    
	    public void Search_Button() {
	    	Search_Button.click();
		    }
	    
	    public void Help_Button() {
	    	Help_Button.click();
		    }
}
