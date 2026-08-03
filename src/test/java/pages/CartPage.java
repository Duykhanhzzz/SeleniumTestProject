package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Shopping Cart Page.
 */
public class CartPage extends BasePage {
    // Element Locators
    private final By checkoutButton = By.id("checkout");
    private final By cartItemName = By.className("inventory_item_name");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Get the name of the first item in the cart.
     */
    public String getFirstItemName() {
        return readText(cartItemName);
    }

    /**
     * Proceed to the checkout steps.
     */
    public void clickCheckout() {
        click(checkoutButton);
    }
}
