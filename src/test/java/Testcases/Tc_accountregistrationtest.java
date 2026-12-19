package Testcases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pageobjects.Accountregistration;
import Pageobjects.Homepage;
import Testbase.Baseclass;

public class Tc_accountregistrationtest extends Baseclass  {

@Test
public void verifyaccount() {
	logger.info("***Starting tc01 acountregistration**");
	try {
	Homepage hp=new Homepage(driver);
	hp.clickMyAccount();
	logger.info("clicked on myaccount link");
	hp.clickRegister();
	logger.info("clicked on reg link");
	Accountregistration ar=new 	Accountregistration(driver) ;
	logger.info("providing customer details");
	ar.setfirstname(randomstring().toUpperCase());	
	ar.setlastname(randomstring().toUpperCase());
	ar.setEmail(randomstring()+"@gmail.com");
	ar.setphone(randomnumber());
//	String password=randomAlphaNumeric();
	ar.setpassword(pass);
	ar.setconfirmpass(pass);
ar.setagree();
ar.setcontinue();
logger.info("validating expct msg");
	String confmmsg=ar.getconfirmationmsg();
	Assert.assertEquals(confmmsg, "Your Account Has Been Created!");
	
	
	}
	catch(Exception e) {
	    logger.error("Test failed due to: ", e);
	    Assert.fail("Test failed: " + e.getMessage());
	
	}
	 logger.info("test case finished");
}

}




