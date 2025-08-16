package BaseSanity;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener  {
	
	  @Override
	  public void onTestSuccess(ITestResult result) {
		  //System.out.println("Test Case is Success");
	  }
	  
	  @Override
	  public void onTestFailure(ITestResult result) {
		  System.out.println("Test Case is falied: " + result.getName());
	  }
}
