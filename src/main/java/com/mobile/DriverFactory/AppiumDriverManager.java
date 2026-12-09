package com.mobile.DriverFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.cucumber.java.Scenario;

import static com.mobile.ConfigReader.ConfigReader.ppty;

public class AppiumDriverManager {

//    private AppiumDriverManager(){
//
//    }
    //    public static AppiumDriverLocalService service;
    private static final ThreadLocal<AppiumDriver> TLDriver = new ThreadLocal<>();
    private static ThreadLocal<AppiumDriverLocalService> service = new ThreadLocal<>();
    public static Scenario scenario;

    public static void startServer(int port)
    {
        AppiumDriverLocalService localService = new AppiumServiceBuilder().usingPort(port).build();
        localService.start();
        service.set(localService);
    }

    public static void stopServer()
    {
        if(service.get()!=null)
        {
            service.get().stop();
            service.remove();
        }
    }

    /*public class AppiumDriverManager {

        public static void initializeDriver(String platform)
                throws Exception {

            if(platform.equalsIgnoreCase("android")) {

                DriverManager.setDriver(
                        AndroidDriverManager.createAndroidDriver());

            } else if(platform.equalsIgnoreCase("ios")) {

                DriverManager.setDriver(
                        IOSDriverManager.createIOSDriver());
            }
        }
    }*/

    public static AppiumDriver InitializeDriver(String platform) throws Exception {

        String executionType = ppty.getProperty("executionType");
        AppiumDriver driver = null;

        if(executionType.toUpperCase().equalsIgnoreCase("LOCAL")) {

            if(platform.toUpperCase().equalsIgnoreCase("ANDROID")) {
                //return AndroidDriverManager.createAndroidDriver();
                driver = AndroidDriverManager.createAndroidDriver();
                TLDriver.set(driver);

            }
            else if(platform.toUpperCase().equalsIgnoreCase("IOS")) {
                //return IOSDriverManager.CreateIOSDriver();
                //driver = AndroidDriverManager.createAndroidDriver();
                //driver = IOSDriverManager.CreateIOSDriver();
                driver = IOSDriverManager.CreateIOSDriver();
                TLDriver.set(driver);
            }

        }
        else if(executionType.toUpperCase().equalsIgnoreCase("REMOTE")) {

            if(platform.toUpperCase().equalsIgnoreCase("ANDROID")) {
                //return BrowserStackManager.BrowserStackAndroidDriver();
                driver = BrowserStackManager.BrowserStackAndroidDriver();
                TLDriver.set(driver);

            }
            else if(platform.toUpperCase().equalsIgnoreCase("IOS")) {
                //return BrowserStackManager.BrowserStackIOSDriver();
                driver = BrowserStackManager.BrowserStackIOSDriver();
                TLDriver.set(driver);
            }

        }

        if (driver == null) {
            throw new RuntimeException("Driver initialization failed. Platform: " + platform + ", Execution: " + executionType);
        }
        // Store driver in ThreadLocal
        //TLDriver.set(driver);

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