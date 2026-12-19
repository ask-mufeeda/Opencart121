
package Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends Basepage {

    public Homepage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[normalize-space()='My Account']")
    WebElement Myaccount;

    @FindBy(xpath = "//a[normalize-space()='Register']")
    WebElement Register;

    @FindBy(xpath = "(//a[normalize-space()='Login'])[1]")
    WebElement linklogin;

    public void clickMyAccount() {
        Myaccount.click();
    }

    public void clickRegister() {
        Register.click();
    }

    public void clicklogin() {
        linklogin.click();
    }
}