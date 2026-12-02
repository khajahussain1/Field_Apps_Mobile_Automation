package com.mobile.MobileDriver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
//import java.net.URL;

import static com.mobile.MobileDriver.AppiumDriverManager.getDriver;
import static com.mobile.MobileDriver.AppiumDriverManager.setDriver;

public class BrowserStackManager {

    /*public static AndroidDriver BrowserStackAndroidDriver()
            throws Exception {

        MutableCapabilities caps = new MutableCapabilities();

        caps.setCapability("platformName", "Android");
        caps.setCapability("automationName", "UiAutomator2");

        return new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
    }*/

    public static AndroidDriver BrowserStackAndroidDriver()
            throws Exception {

        MutableCapabilities caps = new MutableCapabilities();

        caps.setCapability("platformName", "Android");

        return new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
    }


    /*public static AppiumDriver BrowserStackAndroidDriver() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();

//        AppiumDriver androidDriver = new AndroidDriver(new URL("http://hub.browserstack.com/wd/hub"), new org.openqa.selenium.remote.DesiredCapabilities());
        AppiumDriver androidDriver = new AndroidDriver(new URL("http://hub.browserstack.com/wd/hub"), caps);

        //AppiumDriverManager.setDriver(driver);
        setDriver(androidDriver);
        return getDriver();
    }*/


    public static IOSDriver BrowserStackIOSDriver() throws Exception {

        MutableCapabilities caps = new MutableCapabilities();

//        caps.setCapability("platformName", "iOS");
//        caps.setCapability("automationName", "XCUITest");

        return new IOSDriver(new URL("http://127.0.0.1:4723"), caps);
        //return new IOSDriver(new URL("https://hub-cloud.browserstack.com/wd/hub"), caps);
    }


    /*public static IOSDriver BrowserStackIOSDriver() throws Exception {

        MutableCapabilities caps = new MutableCapabilities();

        caps.setCapability("platformName", "iOS");
//        caps.setCapability("automationName", "XCUITest");
//        caps.setCapability("platformsConfig", platformsConfig);

        //IOSDriver iosDriver = new IOSDriver(new URL("http://127.0.0.1:4723"), caps);

        //AppiumDriver iosDriver = new IOSDriver(new URL("https://hub-cloud.browserstack.com/wd/hub"), caps);
//        setDriver(iosDriver);
//        return getDriver();
        return new IOSDriver(new URL("http://127.0.0.1:4723"), caps);
    }*/

    /*public static AppiumDriver BrowserStackIOSDriver() throws Exception {
        //DesiredCapabilities caps = new DesiredCapabilities();

        AppiumDriver iosDriver = new IOSDriver(new URL("http://hub.browserstack.com/wd/hub"), new org.openqa.selenium.remote.DesiredCapabilities());
        //new IOSDriver(new URL("https://hub-cloud.browserstack.com/wd/hub"), caps);
        //AppiumDriverManager.setDriver(driver);
        setDriver(iosDriver);
        return getDriver();
    }*/

    /*public static MutableCapabilities getCapabilities(
            String platformName,
            String deviceName,
            String platformVersion) throws MalformedURLException {

        MutableCapabilities caps = new MutableCapabilities();

        caps.setCapability("platformName", platformName);
        caps.setCapability("deviceName", deviceName);
        caps.setCapability("platformVersion", platformVersion);
        caps.setCapability("project", "Hybrid Mobile Automation");
        caps.setCapability("build", System.getProperty("buildName", "Regression Build"));
        caps.setCapability("name", Thread.currentThread().getName());
        caps.setCapability("interactiveDebugging", true);
        caps.setCapability("networkLogs", true);

        AppiumDriver androidDriver = new AndroidDriver(new URL("http://hub.browserstack.com/wd/hub"), new org.openqa.selenium.remote.DesiredCapabilities());
        setDriver(androidDriver);

        return caps;
    }*/
}
