package com.crm.Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

//import com.crm.POM.LoginPom;

public class BaseClass {
	
	 public static WebDriver driver=null;
	 
	 // LoginPom log = new LoginPom(driver);
	 
	    @BeforeMethod 
	    public void precondition() {
	    	driver=new ChromeDriver();
	    	driver.manage().window().maximize();
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    }
	    @AfterMethod
	    public void postcondition() {
	    	driver.quit();
	    }
}
