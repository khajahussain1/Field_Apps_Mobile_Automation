package com.mobile.stepDefination;

import com.mobile.Pages.AddToCartPage;
import com.mobile.Pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.mobile.DriverFactory.AppiumDriverManager.getDriver;

public class AddToCartSteps {

    private AddToCartPage  addToCartPage;

    @When("select the product")
    public void select_Product() throws InterruptedException {
        addToCartPage = new AddToCartPage(getDriver());
        addToCartPage.select_Product();
    }

    @Then("click on checkout button")
    public void click_on_checkout_button() throws InterruptedException {
        addToCartPage.click_on_checkout_button();
    }

    @And("enter firstname {string} and lastname {string} and zipcode {string}")
    public void enter_CheckOut_Info(String firstName, String lastName, String zipCode) throws InterruptedException {
        addToCartPage.enter_CheckOut_Info(firstName, lastName, zipCode);
    }

    @And("click on continue button")
    public void click_on_continue_button() throws InterruptedException {
        addToCartPage.click_on_continue_button();
    }

    @And("click on finish button")
    public void click_on_finish_button() throws InterruptedException {
        addToCartPage.click_on_finish_button();
    }

    @And("click on backtohome button")
    public void click_on_backtohome_button() throws InterruptedException {
        addToCartPage.click_on_backtohome_button();
    }

    @And("run complete code")
    public void run_complete_code() throws InterruptedException {
        addToCartPage.run_complete_code();
    }

}
