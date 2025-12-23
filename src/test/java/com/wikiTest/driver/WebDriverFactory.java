package com.wikiTest.driver;

import com.wikiTest.configuration.TestConfiguration;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.DriverManagerType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class WebDriverFactory {

    private WebDriverFactory() {
        // Utility class
    }

    private static final Map<String, Supplier<WebDriver>> DRIVER_SUPPLIERS = new HashMap<>();

    static {
        DRIVER_SUPPLIERS.put("chrome", WebDriverFactory::createChromeDriver);
        DRIVER_SUPPLIERS.put("firefox", WebDriverFactory::createFirefoxDriver);
        DRIVER_SUPPLIERS.put("edge", WebDriverFactory::createEdgeDriver);
    }

    public static WebDriver createDriver() {
        String browser = TestConfiguration.getBrowser();
        Supplier<WebDriver> driverSupplier = DRIVER_SUPPLIERS.getOrDefault(browser, WebDriverFactory::createChromeDriver);
        WebDriver driver = driverSupplier.get();
        configureDriver(driver);
        return driver;
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.getInstance(DriverManagerType.CHROME).setup();
        return new ChromeDriver(getChromeOptions());
    }

    private static WebDriver createFirefoxDriver() {
        WebDriverManager.getInstance(DriverManagerType.FIREFOX).setup();
        return new FirefoxDriver(getFirefoxOptions());
    }

    private static WebDriver createEdgeDriver() {
        WebDriverManager.getInstance(DriverManagerType.EDGE).setup();
        return new EdgeDriver(getEdgeOptions());
    }

    private static ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");

        if (TestConfiguration.isHeadless()) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
        }

        // Performance optimizations
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-notifications");

        return options;
    }

    private static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();

        if (TestConfiguration.isHeadless()) {
            options.addArguments("-headless");
        }

        return options;
    }

    private static EdgeOptions getEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("start-maximized");

        if (TestConfiguration.isHeadless()) {
            options.addArguments("--headless");
        }

        return options;
    }

    private static void configureDriver(WebDriver driver) {
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfiguration.getPageLoadTimeout()));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }
}