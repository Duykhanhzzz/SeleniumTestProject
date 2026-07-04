import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SampleTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080", "--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "TC01 - Valid login should redirect user to inventory page")
    public void loginWithValidCredentialsShouldOpenInventory() {
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement inventoryList = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"), "User should be redirected to inventory page after valid login");
        Assert.assertTrue(driver.getTitle().contains("Swag Labs"), "Inventory page title should be Swag Labs");
        Assert.assertTrue(inventoryList.isDisplayed(), "Inventory products should be visible");
    }

    @Test(description = "TC02 - Invalid login should show an error message")
    public void invalidLoginShouldShowErrorMessage() {
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='error']")));

        Assert.assertTrue(errorMessage.getText().contains("Epic sadface"), "Error message should be shown for invalid login");
        Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/"), "User should remain on the login page");
    }
}
