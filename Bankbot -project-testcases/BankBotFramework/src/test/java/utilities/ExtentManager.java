package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        if (extent == null) {

            // Report path
            String reportPath =
                    "reports/ExtentReport.html";

            // Spark Reporter
            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config()
                    .setReportName("BankBot Automation Report");

            sparkReporter.config()
                    .setDocumentTitle("Test Execution Report");

            // Extent Report
            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "BankBot");

            extent.setSystemInfo("Tester", "Harini");

            extent.setSystemInfo("Environment", "QA");
        }

        return extent;
    }
}