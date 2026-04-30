package hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utills.ExtentManager;

public class ReportHooks { 
	
	static ExtentReports extent = ExtentManager.getInstance();
	static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	@Before
	public void startTest(Scenario scenario) {
		
		test.set(extent.createTest(scenario.getName()));
	}
	@After
	public void endTest(Scenario scenario) {
		
		if(scenario.isFailed()) {
			String path = new utills.BaseTest().takeScreenshot(scenario.getName());
			test.get().fail("Test Failed").addScreenCaptureFromPath(path);
		} else {
			test.get().pass("Test Passed");
		}
		extent.flush();
	}
	public static ExtentTest getTest() {
		return test.get();
	}
	

}
