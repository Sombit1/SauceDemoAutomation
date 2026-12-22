package Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;// Main Report Manager
	
	public static ExtentReports getInstance() {  //Reuses the same report instance
		
		if(extent==null) {
			ExtentSparkReporter spark= new ExtentSparkReporter("reports/ExtentReports.html");//Generate the HTML Reports
			
			extent=new ExtentReports();
			extent.attachReporter(spark);// connects the HTML reporter
			
			extent.setSystemInfo("Projects","SauceDemo utomtion");//adds Project Information
			extent.setSystemInfo("Tester","Sombit Chatterjee");//adds Project Information
			extent.setSystemInfo("FrameWork","Selenium Java TestNG");//adds Project Information
		}
		
		return  extent;
	}
}
