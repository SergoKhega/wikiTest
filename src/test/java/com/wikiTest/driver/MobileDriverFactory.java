package com.wikiTest.driver;

import com.wikiTest.configuration.TestConfiguration;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriverException;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class MobileDriverFactory {

    private MobileDriverFactory() {
        // Utility class
    }

    public static AndroidDriver createAndroidDriver() {
        UiAutomator2Options options = createOptions();
        URL appiumServerUrl = getAppiumServerUrl();

        try {
            return new AndroidDriver(appiumServerUrl, options);
        } catch (WebDriverException e) {
            throw new RuntimeException("Failed to create AndroidDriver: " + e.getMessage(), e);
        }
    }

    private static UiAutomator2Options createOptions() {
        UiAutomator2Options options = new UiAutomator2Options();

        // Basic capabilities
        options.setDeviceName(TestConfiguration.getDeviceName());
        options.setPlatformName("Android");

        String platformVersion = TestConfiguration.getPlatformVersion();
        if (!platformVersion.isEmpty()) {
            options.setPlatformVersion(platformVersion);
        }

        // App configuration
        options.setAppPackage(TestConfiguration.getAppPackage());
        options.setAppActivity(TestConfiguration.getAppActivity());

        // Timeouts
        options.setNewCommandTimeout(Duration.ofSeconds(TestConfiguration.getAppiumTimeout()));

        // Additional settings
        options.setNoReset(TestConfiguration.isNoReset());
        options.setAutoGrantPermissions(true);
        options.setCapability("forceAppLaunch", true);
        options.setCapability("unicodeKeyboard", true);
        options.setCapability("resetKeyboard", true);

        return options;
    }

    private static URL getAppiumServerUrl() {
        String url = TestConfiguration.getAppiumServerUrl();

        // Ensure URL has proper format
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "http://" + url;
        }

        // Remove trailing slash if present
        if (url.endsWith("/")) {
            url = url.substring(0, url.length() - 1);
        }

        // Try different URL formats for Appium 1.x vs 2.x
        String[] possibleUrls = {
                url,
                url + "/wd/hub",
                url.replace("/wd/hub", "")
        };

        for (String possibleUrl : possibleUrls) {
            try {
                return new URL(possibleUrl);
            } catch (MalformedURLException e) {
                // Try next format
            }
        }

        throw new IllegalArgumentException("Invalid Appium server URL: " + url);
    }

    public static Capabilities getCapabilities() {
        return createOptions();
    }
}