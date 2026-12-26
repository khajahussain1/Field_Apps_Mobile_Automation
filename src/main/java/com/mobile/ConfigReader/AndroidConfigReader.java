package com.mobile.ConfigReader;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class AndroidConfigReader {
private static final String Android_CONFIG_FILE_PATH = "src/test/resources/deviceProperties/Android.properties";
public static Properties Android_ppty;

static{
    Android_ppty = new Properties();
    try(FileInputStream fis = new FileInputStream(Android_CONFIG_FILE_PATH)){
        Android_ppty.load(fis);

    } catch (IOException e) {
        e.printStackTrace();
    }
}

    public static String Android_getAppiumServerurl() {
        String url = Android_ppty.getProperty("Android.appium.server.url");
        if(url!=null)
        {
            return url;

        }else{
            throw new RuntimeException("url not specified in the Configuration.properties file");
        }
    }

//    public static int Android_getAppiumServerPort() {
//        String value = Android_ppty.getProperty("Android.appium.server.port");
//        int result = value!=null?Integer.parseInt(value) : 0;
//        return result;
//    }

    public static String getString(String key) {
        return Android_ppty.getProperty(key);
    }

//    public static int getInt(String key) {
//        return Integer.parseInt(Android_ppty.getProperty(key));
//    }
    public static int getInt(String key) {
        String value = Android_ppty.getProperty(key);
        int result = value!=null?Integer.parseInt(value) : 0;
        return result;
    }

}