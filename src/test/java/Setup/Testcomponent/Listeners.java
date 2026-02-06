package Setup.Testcomponent;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;
import org.testng.IAnnotationTransformer;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import External.report.Testreports;

public class Listeners extends BaseTest implements ITestListener{
	ExtentReports extent = Testreports.getReportObject();
	ExtentTest test;
	ThreadLocal <ExtentTest> extenttest = new ThreadLocal<>();
	
	
	@Override
    public void onTestStart(ITestResult result) {
        // Called when a test method starts
    	test = extent.createTest(result.getMethod().getMethodName());
    	extenttest.set(test);//unique thread id
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // Called when a test method passes
    	extenttest.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
//Called when a test method fails
    	extenttest.get().fail(result.getThrowable());

        WebDriver driver = getDriver(); // 🔥 ThreadLocal driver

        try {
            String filepath = getScreenshot(result.getMethod().getMethodName());
            extenttest.get().addScreenCaptureFromPath(filepath,
                    result.getMethod().getMethodName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    	  
    @Override
    public void onTestSkipped(ITestResult result) {
        // Called when a test method is skipped
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Called when a test method fails but is within the success percentage
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        // Called when a test fails due to a timeout
    }

    @Override
    public void onStart(ITestContext context) {
        // Called before any test method in the current test class is invoked
    }

    @Override
    public void onFinish(ITestContext context) {
        // Called after all the test methods in the current class have run
    	if(extent !=null) {
    	extent.flush();
    	}
    }
}
