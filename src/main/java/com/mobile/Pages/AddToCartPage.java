package com.mobile.Pages;

import com.google.common.collect.ImmutableMap;
import com.mobile.Utilities.CommonMethods;
import com.mobile.Utilities.WaitUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

import static com.mobile.ConfigReader.ConfigReader.ppty;
import static com.mobile.DriverFactory.AppiumDriverManager.getDriver;

public class AddToCartPage {

    private AppiumDriver driver;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PRODUCTS']")
    @iOSXCUITFindBy(xpath = "homeTitle")
    private WebElement homeTitle;

    @AndroidFindBy(accessibility = "assets/src/img/red-tatt.jpg")
    @iOSXCUITFindBy(accessibility = "assets/src/img/red-tatt.jpg")
    private WebElement assetsred_tat_img;

    @AndroidFindBy(xpath = "//XCUIElementTypeImage[@name='assets/src/img/sauce-pullover.jpg']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='assets/src/img/sauce-pullover.jpg']")
    private WebElement redOnesieImage;

    @AndroidFindBy(xpath = "//android.widget.ScrollView[@content-desc='test-PRODUCTS']/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.ImageView")
//    @iOSXCUITFindBy(accessibility = "assets/src/img/red-tatt.jpg")
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeImage[`name == \"assets/src/img/red-tatt.jpg\"`]")
    private WebElement redTatImage;

    @AndroidFindBy(xpath = "//android.widget.ScrollView[@content-desc='test-PRODUCTS']/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.ImageView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='assets/src/img/red-tatt.jpg']")
    private WebElement redOnesieImage1;

    //@AndroidFindBy(xpath = "//android.widget.TextView[@text='ADD TO CART']")
    @AndroidFindBy(accessibility = "test-ADD TO CART")
    //@iOSXCUITFindBy(accessibility = "test-ADD TO CART")
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name == \"test-ADD TO CART\"`]")
    private WebElement ADD_TO_CART;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"test-Cart\"]/android.view.ViewGroup/android.widget.ImageView")
    //@iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name=\"1\"])[3]")
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name == \"1\"`][3]")
    private WebElement test_Cart;


    @AndroidFindBy(xpath = "(//XCUIElementTypeOther[@name='1'])[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"test-Cart\"]/XCUIElementTypeOther[@name=\"1\"]")
    private WebElement test_Cart1;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CHECKOUT']")
    @iOSXCUITFindBy(accessibility = "test-CHECKOUT")
    private WebElement test_CHECKOUT;

    @AndroidFindBy(accessibility = "test-First Name")
    @iOSXCUITFindBy(accessibility = "test-First Name")
    private WebElement First_Name;

    @AndroidFindBy(accessibility = "test-Last Name")
    @iOSXCUITFindBy(accessibility = "test-Last Name")
    private WebElement Last_Name;

    @AndroidFindBy(accessibility = "test-Zip/Postal Code")
    @iOSXCUITFindBy(accessibility = "test-Zip/Postal Code")
    private WebElement Postal_Code;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CONTINUE']")
    @iOSXCUITFindBy(accessibility = "test-CONTINUE")
    private WebElement test_CONTINUE;

    @AndroidFindBy(accessibility = "test-FINISH")
    //@iOSXCUITFindBy(accessibility = "test-FINISH")
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeOther[`name == \"test-FINISH\"`]")
    private WebElement FINISH;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='BACK HOME']")
    @iOSXCUITFindBy(accessibility = "test-BACK HOME")
    private WebElement BACK_HOME;


    public AddToCartPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(getDriver(), Duration.ofSeconds(15)), this);
    }

    public void select_Product() throws InterruptedException {
        CommonMethods.scrollElement(redTatImage, "down");
        String platform = System.getProperty("platform");
        if(platform.toUpperCase().equalsIgnoreCase("ANDROID")){
            CommonMethods.clickButton(redTatImage);
        }
        CommonMethods.scrollElement(ADD_TO_CART, "down");
    }

    public void click_on_checkout_button() throws InterruptedException {
        CommonMethods.clickButton(test_Cart);
         String platform = System.getProperty("platform");
        if(platform.toUpperCase().equalsIgnoreCase("IOS")){
            CommonMethods.clickButton(test_Cart);
            //CommonMethods.clickButton(test_Cart1);
        }
        CommonMethods.clickButton(test_CHECKOUT);
    }

    public void enter_CheckOut_Info(String firstName, String lastName, String zipCode) throws InterruptedException {
        CommonMethods.enterText(First_Name, firstName);
        CommonMethods.enterText(Last_Name, lastName);
        CommonMethods.enterText(Postal_Code, zipCode);
    }

    public void click_on_continue_button() throws InterruptedException {
        CommonMethods.clickButton(test_CONTINUE);
    }

    public void click_on_finish_button() throws InterruptedException {
        String platform = System.getProperty("platform");
        if (platform.toUpperCase().equalsIgnoreCase("IOS")) {
            CommonMethods.scrollElement(FINISH, "down");
        } else if (platform.toUpperCase().equalsIgnoreCase("ANDROID")) {
            WebElement finish = getDriver().findElement(
                    AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"test-FINISH\"))"));

            finish.click();
        }
    }

    public void click_on_backtohome_button() throws InterruptedException {
        CommonMethods.clickButton(BACK_HOME);
    }

}
