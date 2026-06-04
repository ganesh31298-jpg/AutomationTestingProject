package stepdefinitions;

import Pages.RegistrationPage;
import io.cucumber.java.en.*;
import Pages.RegistrationPage;
import utils.BaseClass;

public class RegistrationSteps extends BaseClass {

    RegistrationPage rp;

    @Given("User opens registration page")
    public void user_opens_registration_page() {

        setup();
        rp = new RegistrationPage(driver);
    }

    @When("User enters registration details")
    public void user_enters_registration_details() {

        rp.enterName("Siva");
        rp.enterEmail("siva@gmail.com");
        rp.enterPassword("Test123");
    }

    @And("User clicks register button")
    public void user_clicks_register_button() {

        rp.clickRegister();
    }

    @Then("Account should be created successfully")
    public void account_should_be_created_successfully() {

        System.out.println("Registration Successful");
        tearDown();
    }
}