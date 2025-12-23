package com.wikiTest.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class MobileBasePage {

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected MobileBasePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public abstract boolean isLoaded();
}