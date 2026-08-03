package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

/**
 * Validates the complete End-to-End purchase flow from login to receipt confirmation.
 */
public class CheckoutTest extends BaseTest {

    @Test(description = "TC03 - End-to-End Purchase Flow of standard item")
    public void completePurchaseE2EFlow() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // 1. Navigate and Login
        loginPage.navigateTo("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(inventoryPage.isInventoryListDisplayed(), "Should reach inventory catalog page");

        // 2. Add product to Cart and verify badge
        String itemToAdd = "sauce-labs-backpack";
        inventoryPage.addProductToCart(itemToAdd);
        Assert.assertEquals(inventoryPage.getCartItemsCount(), "1", "Cart badge should display 1");

        // 3. Open Cart and verify correct item is inside
        inventoryPage.clickCart();
        Assert.assertEquals(cartPage.getFirstItemName(), "Sauce Labs Backpack", "Added item name should match in Cart page");

        // 4. Proceed to Checkout and input customer details
        cartPage.clickCheckout();
        checkoutPage.fillInformation("Jane", "Doe", "12345");

        // 5. Submit transaction & verify receipt complete header
        checkoutPage.clickFinish();
        String successMsg = checkoutPage.getCompleteHeaderText();
        Assert.assertEquals(successMsg, "Thank you for your order!", "E2E checkout confirmation header did not match");
    }
}
