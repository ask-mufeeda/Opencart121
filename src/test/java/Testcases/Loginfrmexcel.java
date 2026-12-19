package Testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjects.Homepage;
import Pageobjects.Loginpage;
import Pageobjects.Myaccountpage;
import Testbase.Baseclass;
import Utilities.DataProviders;

public class Loginfrmexcel extends Baseclass {

   
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)
public void verifylogin(String email,String pwd,String exp) {
		logger.info("***starting login***");
		try {
	 Homepage hp = new Homepage(driver);

     hp.clickMyAccount();

     hp.clicklogin();  // Click Login instead of Register
     
	   Loginpage lp = new Loginpage(driver);

       lp.setEmail(email);

       lp.setPassword(pwd);

       lp.click();

      Myaccountpage mac=new Myaccountpage(driver);
      boolean targetpage=mac.isMyaccountpageExist();
      if(exp.equalsIgnoreCase("Valid")){
    	  if(targetpage==true) {
    		  mac.clickLogout();
    		  Assert.assertTrue(true);
    	  }
    	  else
    	  {
    		  Assert.assertTrue(false);
    	  }
      }
      if(exp.equalsIgnoreCase("Invalid")) {
    	  if(targetpage==true) {
    		  mac.clickLogout();
    		  Assert.assertTrue(false);
    	  }
    	  else
    	  {
    		  Assert.assertTrue(true);
    	  }
      }
      }catch(Exception e) {
    	    e.printStackTrace();
    	    Assert.fail("Test failed due to exception: " + e.getMessage(), e);
    	}
      logger.info("***finished login***");
	}}