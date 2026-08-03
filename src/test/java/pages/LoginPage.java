package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for SauceDemo Login Page.
 */
public class LoginPage extends BasePage {
    // Element Locators
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Interactive Page Actions
    public void navigateTo(String url) {
        driver.get(url);
    }

    public void enterUsername(String username) {
        writeText(usernameInput, username);
    }

    public void enterPassword(String password) {
        writeText(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public String getErrorMessageText() {
        return readText(errorMessage);
    }

    /**
     * Fluent helper to perform complete login step.
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
