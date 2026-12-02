package com.mobile.stepDefination;

import com.mobile.MobileDriver.AppiumDriverManager;
import com.mobile.MobileDriver.BrowserStackManager;
import com.mobile.Utilities.*;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.net.MalformedURLException;
import java.sql.DriverManager;

import static com.mobile.ConfigReader.ConfigReader.ppty;
import static com.mobile.Utilities.MyService.getInstance;

public class Hooks {
//    public static TreeMap<String,String> map = null;
//    public static Logger logger = Logger.getLogger(Hooks.class);
//
//    @Before
//    public static void SetUp(Scenario s)
//    {
//        logger.info("Test case name : "+s.getName());
//    }

    @Before(order =0)
    public void beforeScenarioStart() throws Exception {
       // String platform = System.getProperty("platform");
//        String platform = ppty.getProperty("PLATFORM");
//
//        AppiumDriver driver = BrowserStackManager.createDriver(platform);
        //BrowserStackManager.BrowserStackIOSDriver();

        //DriverManager.setDriver(driver);
        String platform = ppty.getProperty("PLATFORM");
        AppiumDriverManager.InitializeDriver(platform);
//        AppiumDriver driver = AppiumDriverManager.InitializeDriver();
//        AppiumDriverManager.setDriver(driver);
    }

//    @Before(order =1)
//    public void beforeScenario() throws InterruptedException {
////        Comman_Methods.actionInit();
////        WaitUtils.webDriverWaitInit();
////        Comman_Methods.javascriptInit();
//    }

//    @After(order =0)
//    public void afterScenarioFinished() throws InterruptedException {
//        logger.info("_________End of the Scenario ___________");
//    }

    /*@After(order =1)
    public void afterScenario(Scenario scenario) throws InterruptedException {
        if(getDriver()!=null)
        {
            if(scenario.isFailed()){

                String TestCaseName = scenario.getName();
                scenario.log("Current page url is "+getDriver().getCurrentUrl());
                scenario.log(TestCaseName+" is failed "+scenario.isFailed());
                scenario.attach(embedScreenshot(), "image/png", TestCaseName);
                File currentDir = new File(System.getProperty("user.dir")+"/target/Cucumberreports/Screenshots/");
                map = new TreeMap<String, String>();

            }
            logger.info("Test case completed");
        }
        getInstance().flush(0);
        WaitUtils.standedWait(5);
    }*/

    @After
    public static void afterScenario(Scenario ss){
        GlobalVariables.ScenarioName = ss.getName();
        if(ss.isFailed()){
            MyTestResults.takescreenshot();

        }
        getInstance().flush(0);
        AppiumDriverManager.quitDriver();

    }

}

