package Utilities;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports getReport() {

        String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";

        File reportFolder = new File(System.getProperty("user.dir") + "/reports");

        if (!reportFolder.exists()) {
            reportFolder.mkdirs();
        }

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

        sparkReporter.config().setDocumentTitle("Automation Test Report");
        sparkReporter.config().setReportName("OpenCart Automation Testing");

        ExtentReports extent = new ExtentReports();

        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Project", "OpenCart");
        extent.setSystemInfo("Tester", "Mufeeda");
        extent.setSystemInfo("Browser", "Chrome");

        return extent;
    }
}