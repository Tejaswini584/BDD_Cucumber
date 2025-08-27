package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {

    WebDriver driver;

    // Locators
    private By firstName = By.name("firstName");
    private By lastName = By.name("lastName");
    private By phone = By.name("phone");
    private By email = By.id("userName");
    private By address = By.name("address1");
    private By city = By.name("city");
    private By state = By.name("state");
    private By postalCode = By.name("postalCode");
    private By country = By.name("country");
    private By username = By.id("email");
    private By password = By.name("password");
    private By confirmPassword = By.name("confirmPassword");
    private By submitButton = By.name("submit");

    // Constructor
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions (methods)
    public void enterFirstName(String fname) {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterPhone(String ph) {
        driver.findElement(phone).sendKeys(ph);
    }

    public void enterEmail(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterAddress(String addr) {
        driver.findElement(address).sendKeys(addr);
    }

    public void enterCity(String cty) {
        driver.findElement(city).sendKeys(cty);
    }

    public void enterState(String st) {
        driver.findElement(state).sendKeys(st);
    }

    public void enterPostalCode(String code) {
        driver.findElement(postalCode).sendKeys(code);
    }

    public void selectCountry(String countryName) {
        Select drpCountry = new Select(driver.findElement(country));
        drpCountry.selectByVisibleText(countryName);
    }

    public void enterUsername(String uname) {
        driver.findElement(username).sendKeys(uname);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void enterConfirmPassword(String cpwd) {
        driver.findElement(confirmPassword).sendKeys(cpwd);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public boolean isRegistrationSuccessful() {
        return driver.getPageSource().contains("Thank you for registering");
    }
}

