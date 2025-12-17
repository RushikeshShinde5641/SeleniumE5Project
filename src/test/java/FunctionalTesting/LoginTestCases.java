package FunctionalTesting;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Base.BaseClass;
import com.crm.Listeners.MyListeners;
import com.crm.POM.LoginPom;


@Listeners(MyListeners.class)

public class LoginTestCases extends BaseClass {
	
	
	
	  LoginPom log;   

	    @BeforeMethod
	    public void initLoginPom() {
	        log = new LoginPom(driver);  
	    }

 @Test(priority=1)
	    public void TC_OHRM_002() {

	     //   LoginPom log = new LoginPom(driver);
	 

//	        if (log.isUsernameEnabled()) {
//	            System.out.println("Username text field is ENABLED");
//	        } else {
//	            System.out.println("Username text field is DISABLED");
//	        }
	        
	      //  WebElement usernameField = driver.findElement(By.name("username"));
	     	assertTrue(log.isUsernameEnabled(),"username textfield is disabled");
	    }
 
 
 @Test(priority=2)
       public void TC_OHRM_003() {
    
    	   log.username("Admin");
       }
       
 @Test(priority=3)
       public void TC_OHRM_004() {
    	
    	   if (log.isPasswordEnabled()) {
               System.out.println("Password text field is ENABLED");
           } else {
               System.out.println("Password text field is DISABLED");
           }
       }
 
 
 @Test(priority=4)
       public void TC_OHRM_005() {

	 log.password("admin123");
      }
 
 @Test(priority=5)
     public void TC_OHRM_006() {
		log.username("Admin");
        log.password("admin123");
        log.loginButton();
        
        String Expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
        String Actual_url =  driver.getCurrentUrl();   
        assertEquals(Actual_url, Expected_url,"Login Unsuccessfull");
        
//      assertTrue(driver.getCurrentUrl().contains("dashboard"),
//      "Login button was NOT clicked successfully");

     }
 
 @Test(priority=6)
     public void TC_OHRM_007() {
	 log.username("Rushikesh");
     log.password("admin123");
     log.loginButton();
     
     String Expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
     String Actual_url =  driver.getCurrentUrl();   
     assertEquals(Actual_url, Expected_url,"Invalid Credentials");
    }
 
 
 @Test(priority=7)
 public void TC_OHRM_008() {
	 log.username("Admin");
     log.password("Rushikesh123");
     log.loginButton();
     
     String Expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
     String Actual_url =  driver.getCurrentUrl();   
     assertEquals(Actual_url, Expected_url,"Invalid Credentials");
}
 
 
 @Test(priority=8)
 public void TC_OHRM_009() {
	 log.username("Admin");
	    // log.password("Rushikesh123");
	     log.loginButton();
	     
	     String Expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	     String Actual_url =  driver.getCurrentUrl();   
	     assertEquals(Actual_url, Expected_url,"Invalid Credentials");
}
 
 
 @Test(priority=9)
 public void TC_OHRM_010() {
	//log.username("Admin");
     log.password("admin123");
     log.loginButton();
     
     String Expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
     String Actual_url =  driver.getCurrentUrl();   
     assertEquals(Actual_url, Expected_url,"Invalid Credentials");
}
 
 @Test(priority=10)
 public void TC_OHRM_011() {
	//log.username("Admin");
     //log.password("admin123");
     log.loginButton();
     
     String Expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
     String Actual_url =  driver.getCurrentUrl();   
     assertEquals(Actual_url, Expected_url,"Invalid Credentials");
}
 
 
 
}
