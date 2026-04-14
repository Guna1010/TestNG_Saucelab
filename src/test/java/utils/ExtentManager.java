package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {
            long millis = System.currentTimeMillis();
            String path = "./reports/ExtentReport_" + millis + ".html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("Automation Report");
            reporter.config().setDocumentTitle("Sauce Demo");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}