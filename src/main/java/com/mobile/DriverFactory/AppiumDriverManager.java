package com.mobile.DriverFactory;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.Scenario;

import static com.mobile.ConfigReader.ConfigReader.ppty;

public class AppiumDriverManager {

//    private AppiumDriverManager(){
//
//    }
    //    public static AppiumDriverLocalService service;
    private static final ThreadLocal<AppiumDriver> TLDriver = new ThreadLocal<>();
    public static Scenario scenario;

    public static AppiumDriver InitializeDriver(String platform) throws Exception {

        String executionType = ppty.getProperty("executionType");
        AppiumDriver driver = null;

        if(executionType.toUpperCase().equalsIgnoreCase("LOCAL")) {

            if(platform.toUpperCase().equalsIgnoreCase("ANDROID")) {
                //return AndroidDriverManager.createAndroidDriver();
                driver = AndroidDriverManager.createAndroidDriver();

            }
            else if(platform.toUpperCase().equalsIgnoreCase("IOS")) {
                //return IOSDriverManager.CreateIOSDriver();
                //driver = AndroidDriverManager.createAndroidDriver();
                //driver = IOSDriverManager.CreateIOSDriver();
                AndroidDriverManager.createAndroidDriver();
                IOSDriverManager.CreateIOSDriver();
            }

        }
        else if(executionType.toUpperCase().equalsIgnoreCase("REMOTE")) {

            if(platform.toUpperCase().equalsIgnoreCase("ANDROID")) {
                //return BrowserStackManager.BrowserStackAndroidDriver();
                driver = BrowserStackManager.BrowserStackAndroidDriver();

            }
            else if(platform.toUpperCase().equalsIgnoreCase("IOS")) {
                //return BrowserStackManager.BrowserStackIOSDriver();
                driver = BrowserStackManager.BrowserStackIOSDriver();
            }

        }

        if (driver == null) {
            throw new RuntimeException("Driver initialization failed. Platform: " + platform + ", Execution: " + executionType);
        }
        // Store driver in ThreadLocal
        TLDriver.set(driver);

        System.out.println("Platform: " + platform);
        System.out.println("Execution: " + executionType);
        System.out.println("Session ID: " + driver.getSessionId());

        return TLDriver.get();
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