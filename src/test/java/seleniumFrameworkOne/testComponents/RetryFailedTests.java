package seleniumFrameworkOne.testComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryFailedTests implements IRetryAnalyzer {
	
	int count = 0;
	int maxRetry = 1;

	@Override
	public boolean retry(ITestResult result) {
		if(maxRetry<count){
			
			return false;
		}
		count++;
		return true;
	}

}
