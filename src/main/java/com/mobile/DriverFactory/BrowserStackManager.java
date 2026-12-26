package com.mobile.DriverFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.MutableCapabilities;
import java.net.URL;

public class BrowserStackManager {

    public static AndroidDriver BrowserStackAndroidDriver() throws Exception {
        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("automationName", "UiAutomator2");

        return new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
    }

    public static IOSDriver BrowserStackIOSDriver() throws Exception {
        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("platformName", "iOS");
        caps.setCapability("automationName", "XCUITest");

        return new IOSDriver(new URL("http://127.0.0.1:4723"), caps);
    }
}
