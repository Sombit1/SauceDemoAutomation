package Listeners;

import org.openqa.selenium.WebDriver;
import org.testng.*;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Base.DriverFactory;
import Utilities.ExtentManager;
import Utilities.ScreenshotUtils;

public class ExtentTestListener implements ITestListener { //implementing it to capture the result
	
	private static ExtentReports extent=ExtentManager.getInstance();//gets the extentReports Object from our ExtentManager ,
	//we Reuse the same report manager instead of creating  new one for every test
	
	
	private static ThreadLocal<ExtentTest> test= new ThreadLocal<>();//ThredLocal keeps each thread's extent report separate
	
	@Override
	public void onTestStart(ITestResult result) {//this method executes automticlly before  test method starts
		ExtentTest extentTest=extent.createTest(result.getMethod().getMethodName());
		test.set(extentTest);
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		
		test.get().pass("Test Passed");
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		
		test.get().skip("Test Skipped");
	}
	@Override
	public void onTestFailure(ITestResult result) {
		
		test.get().fail(result.getThrowable());// retrieves the exception or assertion error
		String ScreenShotPath;
		try {
			WebDriver driver= DriverFactory.getDriverIfAvailable();
			if(driver!=null) {
			ScreenShotPath=ScreenshotUtils.captureScreenShot(driver,result.getMethod().getMethodName());
			test.get().addScreenCaptureFromPath(ScreenShotPath);//Attaches screenshot to HTML Report
			}
			else {
				test.get().info("Screenshot UnAvailable: Webdriver lredy closed");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void onFinish(ITestContext context) {
		
		extent.flush();//writes the collected report information to the HTML report
	}

}
