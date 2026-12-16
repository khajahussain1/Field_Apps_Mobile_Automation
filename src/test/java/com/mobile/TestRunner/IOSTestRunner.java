package com.mobile.TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

@CucumberOptions(features = {"src/test/resources/features/"}, glue = {"com.mobile.stepDefination", "Hooks"},
        plugin = {"pretty", "json:target/cucumber-reports/ios/cucumber.json",
                "html:target/cucumber-reports/ios/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}, dryRun = false, monochrome = false,
         tags = "@ios")
//"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"

public class IOSTestRunner extends AbstractTestNGCucumberTests {

    @BeforeClass
    @Parameters("platform")
    public void setup(String platform) {
        System.out.println("test runner Platform: " + platform);
        System.setProperty("platform", platform);
    }


    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}
