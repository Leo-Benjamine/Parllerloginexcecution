package External.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Testreports {
	
	public static ExtentReports getReportObject() {
		String path=System.getProperty("user.dir")+"//report//index.html";
		ExtentSparkReporter reporter= new ExtentSparkReporter(path);
		reporter.config().setReportName("Application Result");
		reporter.config().setDocumentTitle("Test Result");
		
		ExtentReports extent= new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Leo Benjamine");
		return extent;
	}
	public static ExtentReports config() {
		// TODO Auto-generated method stub
		return null;
	}

}
