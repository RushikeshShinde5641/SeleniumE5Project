package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecruitementPom {
	
	 public RecruitementPom(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }
	 
	 
	 @FindBy(xpath="//div[@class='oxd-select-text--after']")
	  private WebElement Job_Title_Dropdown;
	 
	 @FindBy(xpath="//input[@placeholder='Enter comma seperated words...']")
	  private WebElement Keywords;
	 
	 @FindBy(xpath="//input[@placeholder='Type for hints...']")
	  private WebElement Candidate_Name;
	 
	
	 @FindBy(xpath="//button[@type='reset']")
	  private WebElement Reset_Button;
	 
	 @FindBy(xpath="//button[@type='submit']")
	  private WebElement Search_Button;
	 
	
	 @FindBy(xpath="//button[text()=' Add ']")
	  private WebElement Add_Button;
	 
	 @FindBy(linkText = "Vacancies")
	  private WebElement Vacancies;
	 
	 
	
	 @FindBy(xpath = "//div[@class='oxd-select-text--after']")
	  private WebElement Vacancies_JobTitle_Dropdown;
	 
	 
	
	 @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--ghost']")
	  private WebElement Vacancy_Reset_Button;
	 
	 
	
	 
	  public void Job_Title_Dropdown() {
	    	Job_Title_Dropdown.click();
		    }
	  
	  public void Keywords(String data) {
             Keywords.sendKeys(data);;
		    }
	  
	  public void Candidate_Name() {
		  Candidate_Name.click();
		    }
	    
	    public void Reset_Button() {
	    	Reset_Button.click();
		    }
	    
	    public void Search_Button() {
	    	Search_Button.click();
		    }
	    
	    public void Add_Button() {
	    	Add_Button.click();
		    }
	    
	    public void Vacancies() {
			  Vacancies.click();
			    }
	    
	    public void Vacancies_JobTitle_Dropdown() {
	    	Vacancies_JobTitle_Dropdown.click();
			    }
	    
	    public void Vacancy_Reset_Button() {
	    	Vacancy_Reset_Button.click();
		    }
}
