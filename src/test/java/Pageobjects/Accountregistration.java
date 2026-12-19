package Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Accountregistration extends Basepage {

	public Accountregistration(WebDriver driver) {
		super(driver);
	}

@FindBy(xpath="//input[@id='input-firstname']")	
WebElement txtFirstname;
	@FindBy(xpath="//input[@id='input-lastname']")
WebElement txtlastname;
	@FindBy(xpath="//input[@id='input-email'] ")
WebElement txtemail;
@FindBy (xpath="//input[@id='input-telephone']")
WebElement txtphone;
@FindBy(xpath="//input[@id='input-password']")
WebElement txtpass;
@FindBy(xpath="//input[@id='input-confirm']")
WebElement txtconfirm;
@FindBy(xpath="//input[@name='agree']")
WebElement chkpolicy;
@FindBy(xpath="	//input[@value='Continue']")
WebElement btncontinue;
@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
WebElement msgconfirmation;

public void  setfirstname(String fname) {
	txtFirstname.sendKeys(fname);
}
public void setlastname(String lname) {
	txtlastname.sendKeys(lname);
	
}
	public void setEmail(String email) {
		txtemail.sendKeys(email);			
	}
	public void setphone(String phone) {
		txtphone.sendKeys(phone);
	}
	public void setpassword(String pass) {
		txtpass.sendKeys(pass);
	}
	public void setconfirmpass(String cfmpass) {
		txtconfirm.sendKeys(cfmpass);
	}
	public void setagree() {
		chkpolicy.click();
	}
	public void setcontinue() {
		btncontinue.click();
	}
	public String getconfirmationmsg() {
		try {
			return(msgconfirmation.getText());
			
		}catch(Exception e) {
			return(e.getMessage());
		}
	}
}

