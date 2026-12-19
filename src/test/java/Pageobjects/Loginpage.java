package Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage extends Basepage {

	public Loginpage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpswd;
	@FindBy(xpath="//input[@value='Login']")
	WebElement btnclick;

	
	public void setEmail(String email) {
	txtemail.sendKeys(email);
}
	public void setPassword(String pass) {
		txtpswd.sendKeys(pass);
	}
	public void click() {
		btnclick.click();
	}
}