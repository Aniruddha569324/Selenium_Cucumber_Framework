package stepdefinations;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utility.Constants;
import utility.Log;
import utility.PropertyFileOperations;


public class LaunchApplication {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage lp = new LoginPage(driver);
    private static final Logger log = Log.getLogger(LaunchApplication.class);

    @Given("User is on the login page")
    public void user_is_on_the_login_page() throws Exception {
        driver.get(PropertyFileOperations.getPropertyValue(Constants.URL));
        log.info("Navigated to login page");
    }

    @When("User enters valid email ID {string} into email field")
    public void user_enters_valid_email_id_into_email_field(String string) throws Exception {
        lp.enterUsername(PropertyFileOperations.getPropertyValue(Constants.USERNAME));
        log.info("Enter user name");
    }

    @When("User enters valid password {string} into password field")
    public void user_enters_valid_password_into_password_field(String string) throws Exception {
        lp.enterPassword(PropertyFileOperations.getPropertyValue(Constants.PASSWORD));
        log.info("Enter password");
    }

    @When("User click on login button")
    public void user_click_on_login_button() {
        lp.clickLogin();
        log.info("Clicked on login button");
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        System.out.println("application successfully logged in");
    }

    @When("User enters invalid email ID {string} into email field")
    public void user_enters_invalid_email_id_into_email_field(String string) throws Exception {
        lp.enterUsername(PropertyFileOperations.getPropertyValue(Constants.LOCKED_USER));
    }
    @When("User enters invalid password {string} into password field")
    public void user_enters_invalid_password_into_password_field(String string) throws Exception {
        lp.enterPassword(PropertyFileOperations.getPropertyValue(Constants.PASSWORD));
    }
    @Then("User should see an error message")
    public void user_should_see_an_error_message() {
        lp.isDisplayedErrorMessage();
        String error_message = lp.getErrorMessageText();
        Assert.assertEquals("Verify error message when user clicked on login button", Constants.LOCKED_ERROR_MESSAGE, error_message);
    }
}
