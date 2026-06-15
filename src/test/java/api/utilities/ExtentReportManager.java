package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter extentSpark;
	public ExtentReports extentReport;
	public ExtentTest extentTest;
	String repName;
	
	@Override
	public void onStart(ITestContext testContext) {
		    String timeStamp= new SimpleDateFormat("yyyy.MM.dd.HH.mm.SS").format(new Date());
		    repName="Test-Report"+timeStamp+".html";
		    extentSpark= new ExtentSparkReporter(".\\reports\\"+repName);
		    
		    extentSpark.config().setDocumentTitle("RestAssuredAutomationProject");
		    extentSpark.config().setReportName("User Pet Store API");
		    extentSpark.config().setTheme(Theme.DARK);
		    
		    extentReport =new ExtentReports();
		    extentReport.attachReporter(extentSpark);
		    extentReport.setSystemInfo("Application", "User Pet Store API");
		    extentReport.setSystemInfo("Operating System", System.getProperty("os.name"));
		    extentReport.setSystemInfo("UserName", System.getProperty("user.name"));
		    extentReport.setSystemInfo("Environment","QA");
		    extentReport.setSystemInfo("user", "VRSWAMY");	
	}
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		    extentTest=extentReport.createTest(result.getName());
		    extentTest.assignCategory(result.getMethod().getGroups());
		    extentTest.createNode(result.getName());
		    extentTest.log(Status.PASS, "Test Passed");
	}
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		extentTest=extentReport.createTest(result.getName());
	    extentTest.assignCategory(result.getMethod().getGroups());
	    extentTest.createNode(result.getName());
	    extentTest.log(Status.FAIL, result.getThrowable().getMessage());
	}
	@Override
	public void onTestSkipped(ITestResult result)
	{
		extentTest=extentReport.createTest(result.getName());
	    extentTest.assignCategory(result.getMethod().getGroups());
	    extentTest.createNode(result.getName());
	    extentTest.log(Status.SKIP, result.getThrowable().getMessage());
	}
	@Override
	public void onFinish(ITestContext context) 
	{
		extentReport.flush();
	}
}
