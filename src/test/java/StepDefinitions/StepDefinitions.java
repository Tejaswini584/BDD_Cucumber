package StepDefinitions;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;
import org.testng.Assert;   // ✅ Use TestNG instead of JUnit
import pages.RegistrationPage;
import utils.DriverFactory;

public class StepDefinitions {

    WebDriver driver = DriverFactory.getDriver();
    RegistrationPage demoPage = new RegistrationPage(driver);

    @Given("the user is on the registration page")
    public void the_user_is_on_the_registration_page() {
        driver.get("https://demo.guru99.com/test/newtours/register.php");
        driver.manage().window().maximize();
    }

    @When("the user enters {string} as first name")
    public void the_user_enters_as_first_name(String fname) {
        demoPage.enterFirstName(fname);
    }

    @When("the user enters {string} as last name")
    public void the_user_enters_as_last_name(String lname) {
        demoPage.enterLastName(lname);
    }

    @When("the user enters {string} as phone")
    public void the_user_enters_as_phone(String phone) {
        demoPage.enterPhone(phone);
    }

    @When("the user enters {string} as email")
    public void the_user_enters_as_email(String email) {
        demoPage.enterEmail(email);
    }

    @When("the user enters {string} as address")
    public void the_user_enters_as_address(String address) {
        demoPage.enterAddress(address);
    }

    @When("the user enters {string} as city")
    public void the_user_enters_as_city(String city) {
        demoPage.enterCity(city);
    }

    @When("the user enters {string} as state")
    public void the_user_enters_as_state(String state) {
        demoPage.enterState(state);
    }

    @When("the user enters {string} as postal code")
    public void the_user_enters_as_postal_code(String postal) {
        demoPage.enterPostalCode(postal);
    }

    @When("the user selects {string} as country")
    public void the_user_selects_as_country(String country) {
        demoPage.selectCountry(country);
    }

    @When("the user enters {string} as username")
    public void the_user_enters_as_username(String uname) {
        demoPage.enterUsername(uname);
    }

    @When("the user enters {string} as password")
    public void the_user_enters_as_password(String pwd) {
        demoPage.enterPassword(pwd);
    }

    @When("the user enters {string} as confirm password")
    public void the_user_enters_as_confirm_password(String cpwd) {
        demoPage.enterConfirmPassword(cpwd);
    }

    @When("the user clicks on submit button")
    public void the_user_clicks_on_submit_button() {
        demoPage.clickSubmit();
    }

    @Then("the registration should be successful")
    public void the_registration_should_be_successful() {
        Assert.assertTrue(demoPage.isRegistrationSuccessful(), "❌ Registration Failed!");
        System.out.println("✅ Registration Successful!");
    }
}
