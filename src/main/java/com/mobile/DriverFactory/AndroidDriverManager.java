package com.mobile.DriverFactory;

import com.mobile.DeviceManager.AndroidDeviceManager;
import com.mobile.ConfigReader.AndroidConfigReader;
import com.mobile.DeviceConfig.AndroidDeviceConfig;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import static com.mobile.ConfigReader.ConfigReader.ppty;

public class AndroidDriverManager {
    private static AppiumDriverLocalService service;

    public static AndroidDriver createAndroidDriver() throws MalformedURLException {
//        service = new AppiumServiceBuilder().withIPAddress("127.0.0.1").usingPort(4723).withTimeout(Duration.ofSeconds(30)).build();
//        service.start();
        //AppiumServerManager.startServer(AndroidConfigReader.Android_getAppiumServerPort());
        AndroidDeviceConfig deviceConfig = AndroidDeviceManager.getInstance();
        String Android_AppType = ppty.getProperty("appType");
        UiAutomator2Options androidOptions= new UiAutomator2Options();
        switch(Android_AppType.toUpperCase())
        {
            case "NATIVE":
                androidOptions.setPlatformName(deviceConfig.getPlatformName());
                androidOptions.setDeviceName(deviceConfig.getDeviceName());
                androidOptions.setAutomationName(deviceConfig.getAutomationName());
                androidOptions.setPlatformVersion(deviceConfig.getPlatformVersion());
                androidOptions.setUdid(deviceConfig.getUdid());
                androidOptions.setSystemPort(deviceConfig.getSystemPort());
                androidOptions.setChromedriverPort(deviceConfig.getChromeDriverPort());
                androidOptions.setMjpegServerPort(deviceConfig.getMjpegServerPort());
                androidOptions.setApp(System.getProperty("user.dir")+deviceConfig.getAppPath());
                androidOptions.setAppPackage(deviceConfig.getAppPackage());
                androidOptions.setAppActivity(deviceConfig.getAppActivity());
                androidOptions.setNoReset(false);
                androidOptions.setFullReset(true);
                System.out.println("Driver started"+deviceConfig.getDeviceName());
                break;

            case "HYBRIDE":
                androidOptions.setPlatformName(deviceConfig.getPlatformName());
                androidOptions.setDeviceName(deviceConfig.getDeviceName());
                androidOptions.setAutomationName(deviceConfig.getAutomationName());
                //android.setPlatformVersion(deviceConfig.getPlatformVersion());
                androidOptions.setUdid(deviceConfig.getUdid());
                androidOptions.setSystemPort(deviceConfig.getSystemPort());
                androidOptions.setChromedriverPort(deviceConfig.getChromeDriverPort());
                androidOptions.setMjpegServerPort(deviceConfig.getMjpegServerPort());
                androidOptions.setApp(deviceConfig.getAppPath());
                androidOptions.setAppPackage(deviceConfig.getAppPackage());
                androidOptions.setAppActivity(deviceConfig.getAppActivity());
                androidOptions.setNoReset(false);
                androidOptions.setFullReset(true);
                System.out.println("Driver started"+deviceConfig.getDeviceName());
                break;

            case "WEBAPP":
                androidOptions.setPlatformName(deviceConfig.getPlatformName());
                androidOptions.setDeviceName(deviceConfig.getDeviceName());
                androidOptions.setAutomationName(deviceConfig.getAutomationName());
                //android.setPlatformVersion(deviceConfig.getPlatformVersion());
                androidOptions.setUdid("emulator-5554");
                androidOptions.setCapability("browserName", "chrome");
//                 return new AndroidDriver(new URL(ConfigReader.getAppiumServerurl()), options);
//                 getDriver().get("https://www.google.com");
                break;

            default:
                throw new RuntimeException("Platform not supported");
        }
        AppiumDriver androidDriver= new AndroidDriver(new URL(AndroidConfigReader.Android_getAppiumServerurl()), androidOptions);
//        AppiumDriver androidDriver=  new AndroidDriver(
//                URI.create(AppiumServerManager.getServerUrl(4723)).toURL(), androidOptions);
        androidDriver.manage().timeouts().implicitlyWait(Duration.ZERO);
        //setDriver(androidDriver);
        System.out.println("ANDROID Session = " + androidDriver.getSessionId());
        System.out.println("ANDROID driver :"+androidDriver);
        return (AndroidDriver) androidDriver;
    }
}
