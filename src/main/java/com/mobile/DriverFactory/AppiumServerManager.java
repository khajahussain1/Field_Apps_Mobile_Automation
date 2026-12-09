package com.mobile.DriverFactory;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumServerManager {
    private static ThreadLocal<AppiumDriverLocalService> service = new ThreadLocal<>();

    public static void startServer(int port)
    {
        AppiumDriverLocalService localService = new AppiumServiceBuilder().usingPort(port).build();
        localService.start();
        service.set(localService);
        System.out.println("Starting Appium server on port " + port);
    }

    public static void stopServer()
    {
        if(service.get()!=null)
        {
            service.get().stop();
            service.remove();
            System.out.println("Stopping Appium server");
        }
    }
}
