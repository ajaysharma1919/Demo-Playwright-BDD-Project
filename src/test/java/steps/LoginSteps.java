package steps;

import factory.PlaywrightFactory;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {
    private LoginPage loginPage;

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        loginPage = new LoginPage(PlaywrightFactory.getPage());
        loginPage.navigateToLoginPage();
    }
    
    @When("the user enters email {string} and password {string}")
    public void the_user_enters_email_and_password(String email, String password) {
        loginPage.enterCredentials(email, password);
    }

    @Then("the system should display the corresponding error message {string}")
    public void verify_dynamic_error_message(String expectedErrorMessage) {
        String actualError = loginPage.getDisplayedErrorMessage();
        // The Tricentis summary error has hidden line breaks, so we check if the actual text contains our expected text
        Assert.assertTrue(actualError.contains(expectedErrorMessage), 
            "Expected error: '" + expectedErrorMessage + "', but found: '" + actualError + "'");
    }

    @When("clicks on the login button")
    public void clicks_on_the_login_button() {
        loginPage.clickLogin();
    }
    
    @Then("the user should be redirected to the dashboard")
    public void verify_dashboard_redirect() {
        // Wait for the redirect to finish before asserting
        PlaywrightFactory.getPage().waitForURL("https://demowebshop.tricentis.com/");
        
     // Tricentis redirects to the base URL on successful login
        Assert.assertEquals(PlaywrightFactory.getPage().url(), "https://demowebshop.tricentis.com/");
    }

    @When("the user clicks on the Forgot Password link")
    public void click_forgot_password() {
        loginPage.clickForgotPassword();
    }

    @Then("the user should be redirected to the password reset page")
    public void verify_password_reset_redirect() {
        // Tricentis redirects to /passwordrecovery
        Assert.assertTrue(PlaywrightFactory.getPage().url().contains("passwordrecovery"));
    }

    @When("the user checks the Remember Me checkbox")
    public void check_remember_me() {
        loginPage.checkRememberMe();
    }

    @Then("the checkbox should remain selected")
    public void verify_remember_me_checked() {
        Assert.assertTrue(loginPage.isRememberMeChecked());
    }
    
 // --- NEW STEP DEFINITIONS ---

    @Then("the password field should be masked")
    public void verify_password_is_masked() {
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password field is not securely masked!");
    }
}