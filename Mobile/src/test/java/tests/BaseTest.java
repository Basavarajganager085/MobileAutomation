package tests;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import core.DriverManager;
import core.ReportManager;

public class BaseTest {

    @BeforeMethod
    public void setUp() {
        DriverManager.initDriver();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            ReportManager.captureScreenshot(DriverManager.getDriver(), result.getName());
        }
        DriverManager.quitDriver();
    }
}