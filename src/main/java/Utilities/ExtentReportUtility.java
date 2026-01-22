package Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportUtility {
	public static final ExtentReports extentReports = new ExtentReports();

	public synchronized static ExtentReports createExtentReports() {
		ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html");
		reporter.config().setDocumentTitle("automation report");
		reporter.config().setReportName("ParaBank");
		reporter.config().setTheme(Theme.DARK);
		extentReports.attachReporter(reporter);
		extentReports.setSystemInfo("host name", "local host");
		extentReports.setSystemInfo("os", "windows10");
		extentReports.setSystemInfo("Name", "Meenakshi");
		return extentReports;
}
}
