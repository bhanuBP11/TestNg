package DataProvider;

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


public  class ReportManager implements ITestListener
{
    public ExtentSparkReporter sparkreporter;
    public ExtentReports extentreporter;
    public ExtentTest test;
    
    //String date = new SimpleDateFormat("YYYY DD MM HH mm ss").format(new Date());
    
    
    public void onStart(ITestContext context)
    {
	//System.out.println(date);
	sparkreporter = new ExtentSparkReporter(System.getProperty("user.dir")  + "/Reports/myreport.html");
	
	sparkreporter.config().setDocumentTitle("AutomationTestsReports");
	sparkreporter.config().setReportName("Functional Testing");
	sparkreporter.config().setTheme(Theme.DARK);
	
	extentreporter = new ExtentReports();
	extentreporter.attachReporter(sparkreporter);
	
	extentreporter.setSystemInfo("Computer Name", "Local Host");
	extentreporter.setSystemInfo("Environment", "QA");
	extentreporter.setSystemInfo("Tester", "Bhanu");
	extentreporter.setSystemInfo("OS", "Windows11");
	extentreporter.setSystemInfo("Browser", "Chrome");
    }
    
    public void onTestStart(ITestResult result)
    {
	System.out.println("Start");
    }
    
    public void onTestSuccess(ITestResult result)
    {
	test = extentreporter.createTest(result.getName());
	test.log(Status.PASS, "Test Case Passed : " + result.getName());
	
	
	
    }
    public void onTestFailure(ITestResult result)
    {	test = extentreporter.createTest(result.getName());
	test.log(Status.FAIL,  "Test Case Passed : " + result.getName());
	test.log(Status.FAIL,  "Test Case Passed : " + result.getThrowable());
	
    }
	
    public void onTestSkipped(ITestResult result)
    {	
	test = extentreporter.createTest(result.getName());
	test.log(Status.PASS, "Test Case Passed : " + result.getName());
    }
   
    public void onFinish(ITestContext context)
    {
	extentreporter.flush();
    }
}
