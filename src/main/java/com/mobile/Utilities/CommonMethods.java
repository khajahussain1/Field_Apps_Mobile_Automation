package com.mobile.Utilities;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.openqa.selenium.*;
import org.apache.log4j.Logger;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

import static com.mobile.ConfigReader.ConfigReader.ppty;
import static com.mobile.DriverFactory.AppiumDriverManager.getDriver;
import static io.appium.java_client.AppiumBy.iOSClassChain;


public class CommonMethods {
    SupportsContextSwitching contextDriver = (SupportsContextSwitching) getDriver();
    public static WaitUtils waitUtils;
    public static JavascriptExecutor js = (JavascriptExecutor) getDriver();
    //public static TouchAction touchAction;
    public Logger logger = Logger.getLogger(CommonMethods.class);

    public static byte[] embedScreenshot(){
        byte[] srcBytes = ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
        return srcBytes;
    }

    public static void clickDropDown(WebElement element) throws InterruptedException {
        waitUtils.waitForElementClickable(element);
        element.click();

           }
    public static void enterText(WebElement element, String value ) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        element.clear();
        element.sendKeys(value);

    }

    public static void clickButton(WebElement element) throws InterruptedException {
        waitUtils.waitForElementClickable(element);
        element.click();
    }

    public static boolean isDisplayed_dropdown_menu(WebElement element) throws InterruptedException {
        try {
            WaitUtils.VisibilityOfElement(element);
            if (element.isDisplayed()) {
                return true;
            }
        }catch(Exception e)
        {
           System.out.println(e+" drop down menu is not displayed");
            //return false;
        }

        return false;
    }

    public static void click_dropdown_Domain(WebElement element) throws InterruptedException {
        waitUtils.waitForElementClickable(element);
        element.click();
    }

    public static void selectCountry(String CountryName)
    {
        getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\""+CountryName+"\"))"));
        getDriver().findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\""+CountryName+"\")")).click();
    }

    //Android Tap on element
    public void android_tap(WebElement element, String elementName) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        getDriver().executeScript("mobile: clickGesture", Map.of("elementId", element));
    }

      //Android Double tap on element
    public void android_doubleTap(WebElement element) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        getDriver().executeScript("mobile: doubleClickGesture", Map.of("elementId", element));
    }

      //Android Long press on element
    public void android_longPress(WebElement element, int durationMs) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        getDriver().executeScript("mobile: longClickGesture", Map.of("elementId", element, "duration", durationMs));
    }


      //Android Swipe on element direction = up/down/left/right
    public void android_swipe(WebElement element, String direction, double percent) {
        getDriver().executeScript("mobile: swipeGesture", Map.of("elementId", element, "direction", direction, "percent", percent));
    }

      //Android Scroll screen direction = up/down/left/right
    public void android_scroll(String direction) {
        Dimension size = getDriver().manage().window().getSize();
        getDriver().executeScript("mobile: scrollGesture", Map.of(
                        "left", 100,
                        "top", 100,
                        "width", size.width - 200,
                        "height", size.height - 200,
                        "direction", direction,
                        "percent", 1.0));
    }

     //Android Scroll until element visible
    public boolean android_scrollToElement(WebElement element, String direction) {
        boolean canScroll = true;
        while (!element.isDisplayed() && canScroll) {
            canScroll = (Boolean) getDriver().executeScript("mobile: scrollGesture", Map.of(
                            "left", 100,
                            "top", 100,
                            "width", 800,
                            "height", 1200,
                            "direction", direction,
                            "percent", 0.8));
        }
        return element.isDisplayed();
    }

      //Android Drag and Drop
    public void android_dragAndDrop(WebElement source, int endX, int endY) {
        getDriver().executeScript("mobile: dragGesture", Map.of("elementId", source, "endX", endX, "endY", endY));
    }

     //Android Enter text
    public void android_enterText(WebElement element, String text) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        element.clear();
        element.sendKeys(text);
    }

     //Android Get text
    public String android_getText(WebElement element) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        return element.getText().trim();
    }

     //Android Check visibility
    public boolean android_isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

     //ios Tap
    public void ios_tap(WebElement element) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        getDriver().executeScript("mobile: tap", Map.of("elementId", element));
    }

     //ios Double Tap
    public void ios_doubleTap(WebElement element) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        getDriver().executeScript("mobile: doubleTap", Map.of("elementId", element));
    }

     // ios Long Press
    public void ios_longPress(WebElement element, int durationSeconds) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        getDriver().executeScript("mobile: touchAndHold", Map.of("elementId", element, "duration", durationSeconds));
    }

     // ios Swipe direction: up/down/left/right
    public static void ios_swipe(WebElement element, String direction) {
        getDriver().executeScript("mobile: swipe", Map.of("elementId", element, "direction", direction));
    }

    // Scroll direction: up/down/left/right
    public static void scrollElement(WebElement element, String direction) throws InterruptedException {
        WaitUtils.standedWait(1);
        String platform = System.getProperty("platform");
        if(platform.toUpperCase().equalsIgnoreCase("ANDROID")) {
            ((JavascriptExecutor) getDriver()).executeScript(
                    "mobile: scrollGesture", ImmutableMap.of(
                            "elementId", ((RemoteWebElement) element).getId(),
                            "direction", "down",
                            "percent", 0.7));
//            js.executeScript("mobile: scrollGesture", Map.of(
//                    "elementId", ((RemoteWebElement) products).getId(),
//                    "direction", "down",
//                    "percent", 0.75));
           // getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().xpath(\""+element+"\"))"));
//            getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" +
//                                    ".scrollIntoView(new UiSelector().description('red-tatt'))"));
//            getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" +
//                                    ".scrollIntoView(new UiSelector().descriptionContains(\"red\"))"));
            //getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().description('red-tatt'))"));
        }else if(platform.toUpperCase().equalsIgnoreCase("IOS")){
            //js.executeScript("mobile: scroll", Map.of("direction", direction));
            //js.executeScript("mobile: scroll", Map.of("name", "assets/src/img/red-tatt.jpg"));
            //js.executeScript("mobile: scroll", Map.of("predicateString","label== 'assets/src/img/red-tatt.jpg'"));
            //js.executeScript("mobile: scroll", Map.of("elementId", "name='assets/src/img/red-tatt.jpg'", "direction", direction));
//            WebElement finish = getDriver().findElement(AppiumBy.iOSClassChain(
//                            "**/XCUIElementTypeImage[`name == \"assets/src/img/red-tatt.jpg\"`]"));
            element.click();
        }
    }

     //ios Scroll
    public static void scrollPage(String direction) throws InterruptedException {
        String platform = System.getProperty("platform");
        WaitUtils.standedWait(1);
       // String platform = System.getProperty("platform");
        if (platform.toUpperCase().equalsIgnoreCase("IOS")) {
            js.executeScript("mobile: scroll", Map.of("direction", direction));
            //js.executeScript("mobile: scroll", Map.of("predicateString", "name == 'test-PRODUCTS'"));
        }
    }

     //ios Scroll To Element
    public void ios_scrollToElement(String predicateString) {
        getDriver().executeScript("mobile: scroll", Map.of("predicateString", predicateString));
    }

     // ios Drag and Drop
    public void ios_dragAndDrop(WebElement source, int endX, int endY) {
        getDriver().executeScript("mobile: dragFromToForDuration", Map.of(
                        "duration", 1.0,
                        "fromX", source.getLocation().getX(),
                        "fromY", source.getLocation().getY(),
                        "toX", endX,
                        "toY", endY));
    }

     // ios Enter Text
    public void ios_enterText(WebElement element, String text) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        element.clear();
        element.sendKeys(text);
    }

     // ios Get Text
    public String ios_getText(WebElement element) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        return element.getText().trim();
    }

     //ios Is Displayed
    public boolean ios_isDisplayed(WebElement element) {

        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void switchToWebView() {
        Set<String> contexts = contextDriver.getContextHandles();
        for (String context : contexts) {
            if (context.contains("WEBVIEW")) {
                contextDriver.context(context);
                return;
            }
        }
        throw new RuntimeException("WEBVIEW not found");
    }

    public void switchToNative() {
        contextDriver.context("NATIVE_APP");
    }

}
