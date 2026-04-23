package com.automation.base;

import com.automation.config.ConfigReader;
import com.automation.utils.ScreenshotUtil;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * BaseTest is the parent class for all tests.
 * Handles driver lifecycle: setup before tests and teardown after.
 *
 * The 'role' parameter is injected via TestNG XML (testng-parallel.xml)
 * allowing the same class to run as customer or seller simultaneously.
 */
public class BaseTest {

    protected ConfigReader config = ConfigReader.getInstance();

    /**
     * @param role Injected by TestNG XML — either "customer" or "seller"
     */
    @Parameters("role")
    @BeforeClass(alwaysRun = true)
    public void setUp(String role) {
        System.out.println("[" + Thread.currentThread().getName() + "] Starting driver for role: " + role);
        DriverManager.initDriver(role);
    }

    @AfterMethod(alwaysRun = true)
    public void captureScreenshotOnFailure(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String testName = result.getName();
            ScreenshotUtil.capture(DriverManager.getDriver(), testName);
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        System.out.println("[" + Thread.currentThread().getName() + "] Quitting driver.");
        DriverManager.quitDriver();
    }
}
