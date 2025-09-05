package DataProvider;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListeners implements ITestListener
{
    public void onStart(ITestContext context)
    {
	System.out.println("Started");
    }
    public void onTestStart(ITestResult result)
    {
	System.out.println("Start");
    }

    public void OnTestSuccess(ITestResult result)
    {
	System.out.println("Success");
    }

    public void onTestFailure(ITestResult result)
    {
	System.out.println("Fail");
    }

    public void onTestSkipped(ITestResult result)
    {
	System.out.println("Skipped");
    }

}
