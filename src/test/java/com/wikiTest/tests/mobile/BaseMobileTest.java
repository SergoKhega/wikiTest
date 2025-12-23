package com.wikiTest.tests.mobile;

import com.wikiTest.configuration.TestConfiguration;
import com.wikiTest.driver.MobileDriverFactory;
import com.wikiTest.util.ScreenshotUtil;
import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = MobileDriverFactory.createAndroidDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            if (TestConfiguration.isTakeScreenshotOnFailure() && result.getStatus() == ITestResult.FAILURE) {
                ScreenshotUtil.takeScreenshot(driver, result.getName());
            }
            driver.quit();
        }
    }

    protected AndroidDriver getDriver() {
        return driver;
    }
}