package com.mobile.DriverFactory;

import com.mobile.DeviceConfig.IOSDeviceConfig;
import com.mobile.DeviceManager.IOSDeviceManager;
import com.mobile.ConfigReader.IOSConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import static com.mobile.ConfigReader.ConfigReader.ppty;

public class IOSDriverManager {

    private static AppiumDriverLocalService service;

    public static IOSDriver CreateIOSDriver() throws MalformedURLException {
//        service = new AppiumServiceBuilder().withIPAddress("127.0.0.1").usingPort(4724).withTimeout(Duration.ofSeconds(30)).build();
//        service.start();
       // AppiumServerManager.startServer(IOSConfigReader.IOS_getAppiumServerPort());
        IOSDeviceConfig iosDeviceConfig = IOSDeviceManager.getInstance();
        String IOS_AppType = ppty.getProperty("appType");
        XCUITestOptions iosOptions= new XCUITestOptions();
        switch(IOS_AppType.toUpperCase())
        {
            case "NATIVE":
                iosOptions.setPlatformName(iosDeviceConfig.getPlatformName());
                iosOptions.setAutomationName(iosDeviceConfig.getAutomationName());
                iosOptions.setDeviceName(iosDeviceConfig.getDeviceName());
                iosOptions.setPlatformVersion(iosDeviceConfig.getPlatformVersion());
                iosOptions.setUdid(iosDeviceConfig.getUdid());
                iosOptions.setDerivedDataPath(iosDeviceConfig.getDerivedDataPath());
                iosOptions.setWdaLocalPort(Integer.valueOf(iosDeviceConfig.getWdaLocalPort()));
                iosOptions.setApp(System.getProperty("user.dir")+iosDeviceConfig.getAppPath());
                break;

            case "HYBRIDE":

                //platform capabilities
                iosOptions.setPlatformName(iosDeviceConfig.getPlatformName());
                iosOptions.setDeviceName(iosDeviceConfig.getDeviceName());
                iosOptions.setAutomationName(iosDeviceConfig.getAutomationName());
                iosOptions.setPlatformVersion(iosDeviceConfig.getPlatformVersion());
                //ios.setApp(iosDeviceConfig.getAppPath());

                //app capabilities
                iosOptions.setBundleId("com.demo.ios");
                iosOptions.setNoReset(true);
                iosOptions.setFullReset(false);
                break;

            case "WEBAPP":
                iosOptions.setPlatformName(iosDeviceConfig.getPlatformName());
                iosOptions.setDeviceName(iosDeviceConfig.getDeviceName());
                iosOptions.setAutomationName(iosDeviceConfig.getAutomationName());
                iosOptions.setPlatformVersion(iosDeviceConfig.getPlatformVersion());
                iosOptions.setUdid("emulator-5554");
                iosOptions.setCapability("browserName", "chrome");
//                 return new AndroidDriver(new URL(ConfigReader.getAppiumServerurl()), options);
//                 getDriver().get("https://www.google.com");
                break;

            default:
                throw new RuntimeException("Platform not supported");
        }
        AppiumDriver iosDriver = new IOSDriver(new URL(IOSConfigReader.IOS_getAppiumServerurl()), iosOptions);
        iosDriver.manage().timeouts().implicitlyWait(Duration.ZERO);
        System.out.println("IOS Session = " + iosDriver.getSessionId());
        //setDriver(iosDriver);
        System.out.println("iosDriver :"+iosDriver);
        return (IOSDriver) iosDriver;
//        URL url = new URL(IOSConfigReader.IOS_getAppiumServerurl());
//
//        return new IOSDriver(url, iosOptions);

    }
}
