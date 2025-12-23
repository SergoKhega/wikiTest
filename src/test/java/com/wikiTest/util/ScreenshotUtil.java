package com.wikiTest.util;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "target/screenshots/";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyyMMdd_HHmmss");

    private ScreenshotUtil() {
        // Utility class
    }

    public static void takeScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            return;
        }

        try {
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            String timestamp = DATE_FORMAT.format(new Date());
            String fileName = String.format("%s_%s.png", testName, timestamp);
            File screenshotFile = new File(screenshotDir, fileName);

            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshot, screenshotFile);

            System.out.println("Screenshot saved: " + screenshotFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
        }
    }
}