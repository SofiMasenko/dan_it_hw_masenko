package aqa_hw7;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test name" + result.getName() + "is starting");
    }


    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test name" + result.getName() + "completed successfully with result " + result.getStatus() );
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test name" + result.getName() + "completed successfully with result " + result.getStatus() );
    }
}
