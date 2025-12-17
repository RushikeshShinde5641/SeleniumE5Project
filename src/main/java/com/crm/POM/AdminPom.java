package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {
	
	public AdminPom(WebDriver driver) {
	       PageFactory.initElements(driver, this);
	  }
	
	
 @FindBy(xpath="//span[text()='Admin']")
	  private WebElement admin;
   
@FindBy(xpath="//label[text()='Username']/following::input[1]")
 private WebElement username;

@FindBy(className="oxd-select-text--after")
private WebElement userRole_Dropdown;


@FindBy(xpath="//button[text()=' Reset ']")
private WebElement Reset_button;

@FindBy(xpath="//button[@type='submit']")
private WebElement Search_button;

@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
private WebElement Add_button;

@FindBy(xpath="//button[@class='oxd-icon-button oxd-table-cell-action-space']")
private WebElement adminDelete_button;

@FindBy(xpath="//div[text()='Admin']/ancestor::div[@role='row']//i[contains(@class,'bi-pencil-fill')]")
private WebElement adminEdit_button;



//in add button

@FindBy(xpath="//div[@class='oxd-select-text--after']/i")
private WebElement UserRole_dropdown;

@FindBy(xpath="//input[@placeholder='Type for hints...']")
private WebElement Add_Emp_Name;

@FindBy(xpath="//input[@autocomplete='off']")
private WebElement Add_Username;


@FindBy(xpath="//input[@type='password']")
private WebElement Add_Password;

@FindBy(xpath="//button[@type='submit']")
private WebElement Add_Save_Btn;







//Job Dropdown
@FindBy(xpath="//li[@class='oxd-topbar-body-nav-tab --parent'][1]")
private WebElement Job_Dropdown;

      //Pag grade
      @FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
      private WebElement Add_Btn;
      
      @FindBy(xpath="//label[text()='Name']/ancestor::div[1]/following-sibling::div/input")
      private WebElement Add_Name;
      
      @FindBy(css="button[type='submit']")
      private WebElement Add_Save;




//Organization Dropdown

@FindBy(xpath="//li[@class='oxd-topbar-body-nav-tab --parent'][2]")
private WebElement Organization_Dropdown;




//Qualification Dropdown

@FindBy(xpath="//li[@class='oxd-topbar-body-nav-tab --parent'][3]")
private WebElement Qualification_Dropdown;





    public void admin() {
   	admin.click();
   }
   
   public void username(String data) {
	  	  username.sendKeys(data);
	    }
   
   public void userRole_Dropdown() {
   	userRole_Dropdown.click();
	    }
   
   public void Reset_button() {
   	Reset_button.click();
	    }
   
   public void Search_button() {
   	Search_button.click();
	    }
   
   public void Add_button() {
   	Add_button.click();
	    }
   
   public void adminDelete_button() {
   	adminDelete_button.click();
	    }
   
   public void adminEdit_button() {
   	adminEdit_button.click();
	    }
}
