Feature: login to the app

  @android_Login
  Scenario: Login to the app with valid credentials in android
    Given the mobile app is launched
    When enter username "standard_user" and password "secret_sauce"
    Then click on submit button
    #And run complete code
    When select the product
    Then click on checkout button
    And enter firstname "Khaja" and lastname "Hussain" and zipcode "518196"
    And click on continue button
    And click on finish button
    And click on backtohome button

  @ios_Login
  Scenario: Login to the app with valid credentials ios
    Given the mobile app is launched
    When enter username "standard_user" and password "secret_sauce"
    Then click on submit button
    When select the product
    Then click on checkout button
    And enter firstname "Shaik" and lastname "Munthaj" and zipcode "518599"
    And click on continue button
    And click on finish button
    And click on backtohome button




