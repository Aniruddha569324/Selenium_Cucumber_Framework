package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.WaitUtility;

public class LoginPage {
    WebDriver driver;

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(name = "login-button")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@class='error-message-container error']")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        WaitUtility.waitForSeconds(driver, 5, usernameField);
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WaitUtility.waitForSeconds(driver, 5, passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        WaitUtility.waitForSeconds(driver, 5, loginButton);
        loginButton.click();
    }

    public void isDisplayedErrorMessage() {
        WaitUtility.waitForSeconds(driver, 5, errorMessage);
        errorMessage.isDisplayed();
    }

    public String getErrorMessageText() {
        WaitUtility.waitForSeconds(driver, 5, errorMessage);
        return errorMessage.getText();
    }
}
