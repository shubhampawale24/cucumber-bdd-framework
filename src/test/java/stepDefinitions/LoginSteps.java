package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage;

    @Given("user is on the login page")
    public void user_is_on_the_login_page() {
        Hooks.driver.get("https://practicetestautomation.com/practice-test-login/");
        loginPage = new LoginPage(Hooks.driver);
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        loginPage.enterUsername("student");
        loginPage.enterPassword("Password123");
    }

    @When("clicks on the login button")
    public void clicks_on_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        String successText = loginPage.getSuccessMessage();
        System.out.println("Success text = " + successText);
        Assert.assertTrue(successText.contains("Logged In Successfully"));
    }
    @When("user enters valid username but wrong password")
    public void user_enters_valid_username_but_wrong_password() {
        loginPage.enterUsername("student");
        loginPage.enterPassword("WrongPassword");
    }

    @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed() {
        String errorText = loginPage.getErrorMessage();   // 👈 use instance
        System.out.println("Error message = " + errorText);
        Assert.assertTrue(errorText.contains("Your password is invalid!"));
    }


}
