package com.mobile.Pages;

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
import java.util.Map;

import static com.mobile.ConfigReader.ConfigReader.ppty;
import static com.mobile.DriverFactory.AppiumDriverManager.getDriver;


public class LoginPage {

    private AppiumDriver driver;

    JavascriptExecutor js = (JavascriptExecutor) getDriver();

    @AndroidFindBy(accessibility = "test-standard_user")
    @iOSXCUITFindBy(accessibility = "test-standard_user")
    private WebElement usernamePassword_button;

    @AndroidFindBy(accessibility = "test-Username")
    @iOSXCUITFindBy(accessibility = "test-Username")
    private WebElement usernameInput;

    @AndroidFindBy(accessibility = "test-Password")
    @iOSXCUITFindBy(accessibility = "test-Password")
    private WebElement passwordInput;

    @AndroidFindBy(accessibility = "test-LOGIN")
    @iOSXCUITFindBy(accessibility = "test-LOGIN")
    private WebElement loginButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PRODUCTS']")
    @iOSXCUITFindBy(xpath = "homeTitle")
    private WebElement homeTitle;


    @AndroidFindBy(accessibility = "assets/src/img/red-tatt.jpg")
    @iOSXCUITFindBy(accessibility = "assets/src/img/red-tatt.jpg")
    private WebElement assetsred_tat_img;

    @AndroidFindBy(xpath = "//XCUIElementTypeImage[@name=\"assets/src/img/sauce-pullover.jpg\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"assets/src/img/sauce-pullover.jpg\"]")
    private WebElement redOnesieImage;

    @AndroidFindBy(xpath = "//android.widget.ScrollView[@content-desc=\"test-PRODUCTS\"]/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.ImageView")
    @iOSXCUITFindBy(accessibility = "assets/src/img/red-tatt.jpg")
    private WebElement redTatImage;

    @AndroidFindBy(xpath = "//android.widget.ScrollView[@content-desc=\"test-PRODUCTS\"]/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.ImageView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='assets/src/img/red-tatt.jpg']")
    private WebElement redOnesieImage1;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"ADD TO CART\"]")
    @iOSXCUITFindBy(accessibility = "test-ADD TO CART")
    private WebElement ADD_TO_CART;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"test-Cart\"]/android.view.ViewGroup/android.widget.ImageView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"test-Cart\"]/XCUIElementTypeOther[@name=\"1\"]")
    private WebElement test_Cart;


    @AndroidFindBy(xpath = "(//XCUIElementTypeOther[@name=\"1\"])[3]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name=\"1\"])[3]")
    private WebElement test_Cart1;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CHECKOUT\"]")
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

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONTINUE\"]")
    @iOSXCUITFindBy(accessibility = "test-CONTINUE")
    private WebElement test_CONTINUE;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"FINISH\"]")
    @iOSXCUITFindBy(accessibility = "test-FINISH")
    private WebElement FINISH;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"BACK HOME\"]")
    @iOSXCUITFindBy(accessibility = "test-BACK HOME")
    private WebElement BACK_HOME;




    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(getDriver(), Duration.ofSeconds(15)), this);
    }

    public void enterUsername(String username) throws InterruptedException {
        WaitUtils.VisibilityOfElement(usernameInput);
        usernameInput.click();
        usernameInput.clear();
        usernameInput.sendKeys("standard_user");
    }

    public void enterPassword(String password) throws InterruptedException {
        WaitUtils.VisibilityOfElement(usernameInput);
        passwordInput.click();
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void submit() throws InterruptedException {
        WaitUtils.waitForElementClickable(usernamePassword_button);
        usernamePassword_button.click();
        WaitUtils.waitForElementClickable(loginButton);
        loginButton.click();
        WaitUtils.standedWait(1);
       //getDriver().executeScript("mobile: swipe", Map.of("elementId", "D3000000-0000-0000-4D7E-000000000000", "direction", "down"));
        //getDriver().executeScript("mobile: swipe", Map.of("elementId", redOnesieImage1, "direction", "up"));
        //getDriver().executeScript("mobile: scroll", Map.of("direction", "down"));
        CommonMethods.scrollPage("down");
        //getDriver().executeScript("mobile: scroll", Map.of("direction", "down", "elementId", ((RemoteWebElement) redOnesieImage1).getId()));
        CommonMethods.scrollElement(redOnesieImage1, "down");
        //getDriver().executeScript("mobile: tap", Map.of("elementId", redTatImage));
        redTatImage.click();
        WaitUtils.standedWait(1);
        CommonMethods.scrollPage("down");
        //getDriver().executeScript("mobile: scroll", Map.of("direction", "down"));
        ADD_TO_CART.click();
        WaitUtils.standedWait(1);
        test_Cart.click();
        WaitUtils.standedWait(1);
//        String platform = ppty.getProperty("PLATFORM");
        String platform = System.getProperty("platform");
        if(platform.contains("IOS")){
            test_Cart1.click();
            test_Cart1.click();
        }

        test_CHECKOUT.click();
        First_Name.sendKeys("khaja");
        Last_Name.sendKeys("hussain");
        Postal_Code.sendKeys("518196");
        test_CONTINUE.click();
        //getDriver().executeScript("mobile: scroll", Map.of("direction", "down"));
        CommonMethods.scrollPage("down");
        FINISH.click();
        BACK_HOME.click();
        //getDriver().executeScript("mobile: scroll", Map.of("predicateString", ((RemoteWebElement) redOnesieImage).getId()));
    }

    /*public boolean isHomeDisplayed() {
        try {
            return waitFor(homeTitle).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public boolean isUsernameDisplayed() {
        return waitFor(usernameInput).isDisplayed();
    }

    public boolean isPasswordDisplayed() {
        return waitFor(passwordInput).isDisplayed();
    }*/

//    private WebElement waitFor(WebElement element) {
//        return new WebDriverWait(getDriver(), Duration.ofSeconds(15))
//                .until(ExpectedConditions.visibilityOf(element));
//    }
}
