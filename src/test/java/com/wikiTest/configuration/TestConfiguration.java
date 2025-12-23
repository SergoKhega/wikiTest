package com.wikiTest.configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestConfiguration {

    private static final Properties PROPERTIES = new Properties();
    private static final String CONFIG_FILE = "config.properties";

    static {
        loadProperties();
    }

    private TestConfiguration() {
        // Utility class
    }

    private static void loadProperties() {
        try (InputStream input = TestConfiguration.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input != null) {
                PROPERTIES.load(input);
            }
        } catch (IOException e) {
            System.err.println("Unable to load config.properties, using default values");
        }
    }

    private static String getProperty(String key, String defaultValue) {
        return System.getProperty(key, PROPERTIES.getProperty(key, defaultValue));
    }

    private static boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = getProperty(key, String.valueOf(defaultValue));
        return Boolean.parseBoolean(value);
    }

    private static int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key, String.valueOf(defaultValue));
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    // Web Configuration
    public static String getWebBaseUrl() {
        return getProperty("web.base.url", "https://en.wikipedia.org");
    }

    public static String getBrowser() {
        return getProperty("browser", "chrome").toLowerCase();
    }

    public static boolean isHeadless() {
        return getBooleanProperty("headless", false);
    }

    public static int getWebDriverTimeout() {
        return getIntProperty("web.driver.timeout", 15);
    }

    public static int getPageLoadTimeout() {
        return getIntProperty("page.load.timeout", 30);
    }

    // Mobile Configuration
    public static String getAppiumServerUrl() {
        return getProperty("appium.server.url", "http://127.0.0.1:4723");
    }

    public static String getDeviceName() {
        return getProperty("device.name", "Android Emulator");
    }

    public static String getPlatformVersion() {
        return getProperty("platform.version", "11.0");
    }

    public static String getAppPackage() {
        return getProperty("app.package", "org.wikipedia");
    }

    public static String getAppActivity() {
        return getProperty("app.activity", "org.wikipedia.main.MainActivity");
    }

    public static int getAppiumTimeout() {
        return getIntProperty("appium.timeout", 25);
    }

    public static boolean isNoReset() {
        return getBooleanProperty("appium.noreset", true);
    }

    // Test Configuration
    public static boolean isTakeScreenshotOnFailure() {
        return getBooleanProperty("screenshot.on.failure", true);
    }

    public static String getTestEnvironment() {
        return getProperty("test.environment", "local");
    }
}