package com.mobile.Pages;

import com.mobile.Utilities.CommonMethods;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;
import static com.mobile.DriverFactory.AppiumDriverManager.getDriver;


public class LoginPage {

    private AppiumDriver driver;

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


    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(getDriver(), Duration.ofSeconds(15)), this);
    }

    public void enter_UserName_Password(String username, String passwrd) throws InterruptedException {
        CommonMethods.clickButton(usernamePassword_button);
    }

    public void submit_LoginButton() throws InterruptedException {
        CommonMethods.clickButton(loginButton);
    }
}
