package listeners;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import base.BaseTest;
import extentReports.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener{
	ExtentTest test;
	ExtentReports extent = ExtentReporterNG.getReportObject();
	
	//each thread have its own copy of a variable
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal <ExtentTest>();
	

	@Override
	public void onTestStart(ITestResult result) {
		// get the Test Cases Method Name
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
		
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test Passed");
		
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		extentTest.get().log(Status.FAIL, "Test Failed");
		// get the what error is generate
		test.fail(result.getThrowable());
		
		try {
			driver = ((BaseTest) result.getInstance()).getDriver();
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		
		}
		
		String filePath = null;
		try {
			filePath = getScreenshort(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
		
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		extentTest.get().log(Status.SKIP, "Test Skipped");	
	}
	
	@Override
	public void onFinish(ITestContext context) {
	    extent.flush();
	}
}
