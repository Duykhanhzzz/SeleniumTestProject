package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

/**
 * Validates login functionalities using the Page Object Model.
 */
public class LoginTest extends BaseTest {

    @Test(description = "TC01 - Valid login should redirect user to inventory page")
    public void loginWithValidCredentialsShouldOpenInventory() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        loginPage.navigateTo("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(inventoryPage.isInventoryListDisplayed(), "Inventory products should be visible after login");
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"), "Should be redirected to inventory page");
        Assert.assertTrue(driver.getTitle().contains("Swag Labs"), "Title should be Swag Labs");
    }

    @Test(description = "TC02 - Invalid login should show an error message")
    public void invalidLoginShouldShowErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.navigateTo("https://www.saucedemo.com/");
        loginPage.login("locked_out_user", "wrong_password");

        String errorMessageText = loginPage.getErrorMessageText();
        Assert.assertTrue(errorMessageText.contains("Epic sadface"), "Error message should show Epic sadface");
        Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/"), "Should remain on login page");
    }
}
