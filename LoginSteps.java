package stepdefinitions;

import io.cucumber.java.en.*;
import Pages.LoginPage;
import utils.BaseClass;

public class LoginSteps extends BaseClass {

    LoginPage lp;

    @Given("User launches the browser")
    public void user_launches_browser() {

        setup();
        lp = new LoginPage(driver);
    }

    @When("User enters valid email and password")
    public void user_enters_valid_email_and_password() {

        lp.enterEmail("test@gmail.com");
        lp.enterPassword("Test123");
    }

    @And("User clicks login button")
    public void user_clicks_login_button() {

        lp.clickLogin();
    }

    @Then("User should login successfully")
    public void user_should_login_successfully() {

        System.out.println("Login Successful");
        tearDown();
    }
}