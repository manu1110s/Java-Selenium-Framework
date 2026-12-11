package seleniumFrameworkOne.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtReport {
	
	 
	
	public static ExtentReports extentReportConfig()
	{
		String filePath = "C:\\Users\\manoh\\eclipse-workspace\\SeleniumFrameworkOne\\reports\\new\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(filePath);
		reporter.config().setDocumentTitle("Test Results");	
		reporter.config().setReportName("Automation Test Results");
		ExtentReports extentReport = new ExtentReports();
		extentReport.attachReporter(reporter);		// attach the report to the main class object and the reporter object will pass on all the config details to main class obj
		extentReport.setSystemInfo("Tester", "Manohar");// set tester info
		return extentReport;
	}

}
