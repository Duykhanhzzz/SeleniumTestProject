package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Inventory (Products) Catalog Page.
 */
public class InventoryPage extends BasePage {
    // Element Locators
    private final By inventoryList = By.className("inventory_list");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartButton = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verify if the product catalog list is displayed.
     */
    public boolean isInventoryListDisplayed() {
        try {
            return waitForVisibility(inventoryList).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Add a product to the cart using its hyphenated item ID (e.g., "sauce-labs-backpack").
     */
    public void addProductToCart(String productNameId) {
        By addToCartButton = By.id("add-to-cart-" + productNameId);
        click(addToCartButton);
    }

    /**
     * Get the current count from the shopping cart badge.
     */
    public String getCartItemsCount() {
        return readText(cartBadge);
    }

    /**
     * Open the shopping cart page.
     */
    public void clickCart() {
        click(cartButton);
    }
}
