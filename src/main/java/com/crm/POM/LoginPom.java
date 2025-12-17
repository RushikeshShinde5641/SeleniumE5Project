package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPom {

	  public LoginPom(WebDriver driver) {
		  PageFactory.initElements(driver, this);
	  }
	  
	  
	@FindBy(name="username")
	  private WebElement username;
	  
	  @FindBy(css="input[type='password']")
	  private WebElement password;
	  
	  @FindBy(xpath="//button[@type='submit']")
	  private WebElement login_button;
	  
	  @FindBy(xpath="//p[text()='Forgot your password?']")
	  private WebElement forgot_password;
	  
	
	  public void username(String data) {
		  username.sendKeys(data);
		 
	  }
	  
	  
	  public boolean isUsernameEnabled() {
		 return username.isEnabled();
	  }
	  
	  public void usernameData(String data) {
		  username.getText();
	  }
	  
	  
	  public void password(String data) {
		  password.sendKeys(data);
	  }
	  
	  public boolean isPasswordEnabled() {
		 return password.isEnabled();
	  }
	  
	  public void loginButton() {
		  login_button.click();
	  }
	  
	  public void forgotpassword() {
		  forgot_password.click();
	  }
}
