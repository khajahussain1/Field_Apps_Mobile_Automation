package com.mobile.MobileDriver;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.Scenario;

import java.net.MalformedURLException;

import static com.mobile.ConfigReader.ConfigReader.ppty;

public class AppiumDriverManager {

    //    public static AppiumDriverLocalService service;
    private static final ThreadLocal<AppiumDriver> TLDriver = new ThreadLocal<>();
    public static Scenario scenario;

    public static AppiumDriver InitializeDriver(String platform) throws Exception {

        String executionType = ppty.getProperty("executionType");

        if(executionType.toUpperCase().equalsIgnoreCase("LOCAL")) {

            if(platform.toUpperCase().equalsIgnoreCase("ANDROID")) {
                return AndroidDriverManager.createAndroidDriver();

            }
            else if(platform.toUpperCase().equalsIgnoreCase("IOS")) {
                return IOSDriverManager.CreateIOSDriver();
            }

        }
        else if(executionType.toUpperCase().equalsIgnoreCase("REMOTE")) {

            if(platform.toUpperCase().equalsIgnoreCase("ANDROID")) {
                return BrowserStackManager.BrowserStackAndroidDriver();

            }
            else if(platform.toUpperCase().equalsIgnoreCase("IOS")) {
                return BrowserStackManager.BrowserStackIOSDriver();
            }

        }

        throw new RuntimeException("Platform not supported");
    }

    public static AppiumDriver getDriver() {
        AppiumDriver driver = TLDriver.get();
        if (driver == null) {
            throw new RuntimeException("Driver not initialized");
        }
        return TLDriver.get();
    }

    public static void setDriver(AppiumDriver appiumDriver) {
        TLDriver.set(appiumDriver);
    }

    public static void quitDriver() {
        AppiumDriver driver = TLDriver.get();
        try {
            if (driver != null)
                driver.quit();
        } finally {
            TLDriver.remove();
        }
    }

}