package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter("test-output/ExtentReport.html");

            sparkReporter.config().setReportName("GUI Automation Capstone Report");
            sparkReporter.config().setDocumentTitle("Automation Test Report");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project Name", "GUI Automation Capstone Project");
            extent.setSystemInfo("Tester", "Abhishek Singh");
            extent.setSystemInfo("Website", "https://testautomationpractice.blogspot.com");
            extent.setSystemInfo("Automation Tool", "Selenium WebDriver");
            extent.setSystemInfo("Testing Framework", "TestNG");
            extent.setSystemInfo("Build Tool", "Maven");
            extent.setSystemInfo("Browser", "Chrome");
        }

        return extent;
    }
}