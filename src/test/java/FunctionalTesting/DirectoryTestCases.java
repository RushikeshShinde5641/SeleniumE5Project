package FunctionalTesting;

import static org.testng.Assert.*;
//import static org.testng.Assert.assertNotEquals;

import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.Base.BaseClass;
import com.crm.POM.DirectoryPom;
import com.crm.POM.LoginPom;

public class DirectoryTestCases extends BaseClass {
	 LoginPom log;
	 DirectoryPom dir;   

	    @BeforeMethod
	    public void initLoginPom() {
	        log = new LoginPom(driver);  
	        dir = new DirectoryPom(driver);  
	    }

@Test(priority=1)
	    public void TC_OHRM_021() {

	    
          log.username("Admin");
          log.password("admin123");
          log.loginButton();
          
          String beforeClick = driver.getCurrentUrl();
          dir.Directory();
          String afterClick = driver.getCurrentUrl();

          assertNotEquals(beforeClick, afterClick,"Directory button not clicked");
          
       }

 
@Test(priority=2)
     public void TC_OHRM_022() {
	  log.username("Admin");
      log.password("admin123");
      log.loginButton();
      dir.Directory();
      // WebElement present=dir.Directory_Nav();
      
        }
   
//@Test(priority=3)
//     public void TC_OHRM_023() {
//   	  
//     }
// 
//@Test(priority=4)
//     public void TC_OHRM_024() {
//   	  
//     }
//
//@Test(priority=5)
//     public void TC_OHRM_025() {
//   	  
//     }
//  
//@Test(priority=6)
//     public void TC_OHRM_026() {
//   	  
//     }
//   
//@Test(priority=7)
//     public void TC_OHRM_027() {
//   	  
//     }
// 
//
//@Test(priority=8)
//     public void TC_OHRM_028() {
//   	  
//     }
//     
//@Test(priority=9) 
//public void TC_OHRM_029() {
//   	  
//     }
// 
//@Test(priority=10)
//     public void TC_OHRM_030() {
//   	  
//     }

}
