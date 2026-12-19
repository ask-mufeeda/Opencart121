package Pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Myaccountpage extends Basepage {

    public Myaccountpage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath="//h2[normalize-space()='My Account']")
    WebElement msgheading;

    @FindBy(xpath="//a[normalize-space()='Logout']")
    WebElement logoutlink;

    public boolean isMyaccountpageExist() {
        try {
            return msgheading.isDisplayed();
        }
        catch(Exception e) {
            return false;
        }
    }

    public void clickLogout() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement myaccount = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@class,'dropdown-toggle') and contains(.,'My Account')]")));

        myaccount.click();

        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Logout']")));

        logout.click();
    }
}