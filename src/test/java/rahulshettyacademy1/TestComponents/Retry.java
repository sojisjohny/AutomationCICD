package rahulshettyacademy1.TestComponents;


import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


public class Retry implements IRetryAnalyzer {

	public boolean retry(ITestResult result) {
		int count = 0;
		int maxTry = 1;

		if (count< maxTry) {
			count++;
			return true;
		}
		System.out.println(count);
		return false;
		
	}

}
