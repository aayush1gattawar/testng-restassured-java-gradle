package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ISuite;
import org.testng.ISuiteListener;

/**
 * TestNG Listener implementation for logging test execution events
 * Demonstrates @Listeners annotation usage
 */
public class TestListener implements ITestListener, ISuiteListener {
    
    // Suite level events
    @Override
    public void onStart(ISuite suite) {
        System.out.println("=== SUITE STARTED: " + suite.getName() + " ===");
    }
    
    @Override
    public void onFinish(ISuite suite) {
        System.out.println("=== SUITE FINISHED: " + suite.getName() + " ===");
    }
    
    // Test level events
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("TEST STARTED: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✓ TEST PASSED: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("✗ TEST FAILED: " + result.getMethod().getMethodName());
        System.out.println("Failure reason: " + result.getThrowable().getMessage());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⚠ TEST SKIPPED: " + result.getMethod().getMethodName());
    }
}
