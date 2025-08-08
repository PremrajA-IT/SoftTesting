package TestComponent;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import properiesFiles.ExtentReporterNG;

public class Listeners extends BaseTest  implements ITestListener{
	ExtentTest test;
	ExtentReports extent=ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest=new ThreadLocal<ExtentTest>(); // override object issue solve.
	  @Override
	    public void onTestStart(ITestResult result) {
	    test=extent.createTest(result.getMethod().getMethodName());
	    extentTest.set(test); // unique thread
	     // test.log(Status.PASS, "Test passed");
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        // This will execute when any test passes
	    	test.log(Status.PASS, "Test passed successfully");
	    }
	   @Override
	    public void onTestFailure(ITestResult result) {
	        // This will execute when any test fails
	     //1  test.fail(result.getThrowable());
	       extentTest.get().fail(result.getThrowable());
	       try {
			driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}     
	      String filepath = null;
		try {
			filepath = getScreenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	       test.addScreenCaptureFromPath(filepath ,result.getMethod().getMethodName());
	       
	    } 

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        // This will execute when any test is skipped
	        System.out.println("Test Skipped: " + result.getName());
	    }

	    @Override
	    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	        // This will execute when test fails but within success percentage
	        System.out.println("Test Partially Failed: " + result.getName());
	    }

	    @Override
	    public void onStart(ITestContext context) {
	        // This will execute before the test suite starts
	        System.out.println("Test Suite Started: " + context.getName());
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        // This will execute after the test suite finishes
	        extent.flush();
	    }
	

}
