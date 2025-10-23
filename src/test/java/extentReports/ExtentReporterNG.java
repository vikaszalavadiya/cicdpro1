package extentReports;

import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporterNG {

	//ExtentReports extent;

	public static ExtentReports getReportObject() {

		String path = System.getProperty("user.dir") + "/reports/index.html";

		// Create Spark Reporter
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);

		reporter.config().setDocumentTitle("Automation Test Results");
		reporter.config().setReportName("Central Application");
		reporter.config().setTheme(Theme.DARK);
		//reporter.config().setEncoding("UTF-8");
		reporter.config().setTimelineEnabled(true);
		reporter.config().setOfflineMode(true);
		reporter.config().setTimeStampFormat("dd MMM yyyy HH:mm:ss");
		reporter.config().setJs("console.log('Extent Report Loaded');");
		reporter.config().setCss(".badge-primary { background-color: #00bcd4; }");

		// Create ExtentReports instance
		ExtentReports extent = new ExtentReports();

		// Attach reporter
		extent.attachReporter(reporter);

		// Set system/environment info
		extent.setSystemInfo("Tester", "Vikas Zalavadiya");
		extent.setSystemInfo("Environment", "Staging");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("OS", System.getProperty("os.name"));
		extent.setSystemInfo("Java Version", System.getProperty("java.version"));

		// Add custom runner output (optional)
		extent.addTestRunnerOutput("Test execution started...");

		return extent;

	}

}
