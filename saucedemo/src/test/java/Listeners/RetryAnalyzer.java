package Listeners;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriverException;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{
	
	int retrycount=0;
	int maxRetryCount=2;
	
	@Override
	public boolean retry(ITestResult result) {
		
		Throwable exception= result.getThrowable();
		boolean retryable=exception instanceof StaleElementReferenceException || exception instanceof TimeoutException || exception instanceof WebDriverException ;
		if(retryable && retrycount<maxRetryCount) {
			retrycount++;
			
			System.out.print("Retrying test" + result.getName()+" | Attempt: "+ retrycount);
			return true;
		}
		
		return false;
	}

}
