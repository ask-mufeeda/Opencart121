package Testbase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Utilities.ExtentReportManager;

public class Baseclass {

    public WebDriver driver;
    public Logger logger;
    public Properties p = new Properties();

    public static ExtentReports extent;
    public ExtentTest extentTest;

    @BeforeClass
    @Parameters({"os", "browser"})
    public void setup(String os, String br) throws IOException {

        // Loading config.properties file
        FileReader file = new FileReader("./src//test//resources//config.properties");
        p.load(file);
        file.close();

        logger = LogManager.getLogger(this.getClass());

        // Initialize Extent Report
        if (extent == null) {
            extent = ExtentReportManager.getReport();
        }

        switch (br.toLowerCase().trim()) {

        case "chrome":
            driver = new ChromeDriver();
            break;

        case "edge":
            driver = new EdgeDriver();
            break;

        case "firefox":
            driver = new FirefoxDriver();
            break;

        default:
            throw new IllegalArgumentException("Invalid browser: " + br);
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get(p.getProperty("appURL2"));

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());
    }

    @BeforeMethod
    public void createTestReport() {

        extentTest = extent.createTest(
                Thread.currentThread().getStackTrace()[1].getMethodName());
    }

    @AfterMethod
    public void updateTestReport(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {
            extentTest.pass("Test Passed");
        }
        else if (result.getStatus() == ITestResult.FAILURE) {
            extentTest.fail(result.getThrowable());
        }
        else if (result.getStatus() == ITestResult.SKIP) {
            extentTest.skip("Test Skipped");
        }
    }

    @AfterClass
    public void down() {
        driver.quit();
    }

    @AfterClass(alwaysRun = true)
    public void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }

    public String randomstring() {
        String generatedstring = RandomStringUtils.randomAlphabetic(5);
        return generatedstring;
    }

    public String randomnumber() {
        String generatednum = RandomStringUtils.randomNumeric(10);
        return generatednum;
    }

    protected String pass = alphanumericval();

    public String alphanumericval() {
        String generatedstring = RandomStringUtils.randomAlphabetic(5);
        String generatednum = RandomStringUtils.randomNumeric(2);
        return (generatednum + "@" + generatedstring);
    }
}