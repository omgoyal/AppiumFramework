package org.TestUtils;

import org.Utils.AppiumUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG extends AppiumUtils {
	
	static ExtentReports extent;
	
	public static ExtentReports getReporterObject() {
	
		String path = System.getProperty("user.dir") + "\\reports\\Automation_Report_"
		        + getTimeStamp() + ".html";
	ExtentSparkReporter reporter= new ExtentSparkReporter(path);
	reporter.config().setReportName("Mobile Automation Result");
	reporter.config().setDocumentTitle("Test Results");
	
	extent= new ExtentReports();
	extent.attachReporter(reporter);
	extent.setSystemInfo("Author", "Om Goyal");
	return extent;
	}
	

}
