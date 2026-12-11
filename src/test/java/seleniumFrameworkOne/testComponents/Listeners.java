package seleniumFrameworkOne.testComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import seleniumFrameworkOne.resources.ExtReport;

public class Listeners extends BaseTest implements ITestListener {
	
	// always remember the life of the object returned from one method/class used here should be used appopriately otherwise we will end up facing null pointer ex
	
	ExtentReports extRep =ExtReport.extentReportConfig();
	ExtentTest test;
	///In order to run the tests in parallel and avoid miss interpretation of test results as the test object is accessed by more than one thread at the sametime
	/// we use THread local concept where each testcases is represented by unique thread-id

	ThreadLocal<ExtentTest> thrdLocal = new ThreadLocal<ExtentTest>();


	@Override
	public void onTestStart(ITestResult result) {
		
	
	test = extRep.createTest(result.getMethod().getMethodName());
	thrdLocal.set(test); // each test case is assigned unique thread id
//	ITestListener.super.onTestStart(result);


	}

	@Override
	public void onTestSuccess(ITestResult result) {
//		test.log(Status.PASS, "Test Passed successfully");		
		thrdLocal.get().log(Status.PASS, "Test Passed successfully");//instead above step thread local uses this one
	}

	@Override
	public void onTestFailure(ITestResult result) {
//		test.log(Status.FAIL, "Test Failed");	
//		test.log(Status.FAIL, result.getThrowable());
		thrdLocal.get().log(Status.FAIL, "Test Failed");//instead above step thread local uses this one
		thrdLocal.get().log(Status.FAIL, result.getThrowable());//instead above step thread local uses this one
		
		//capture screenshot
		
		///Here while calling the getScrenshot method remember that Takesscreenshot class uses driver. This driver has to be given life from result parameter
		/// of ITestResult otherwise you will face null pointer exception
		try {
			driver = (WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (IllegalArgumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchFieldException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String filePath = null;
		try {
			 filePath = getScreenShot(result.getMethod().getMethodName() ,driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
		thrdLocal.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
//		ITestListener.super.onTestFailure(result);
//		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		extRep.flush(); // IF you dont use flush then the reports will not be generated *******IMPORTANT*******
		
	}

}
