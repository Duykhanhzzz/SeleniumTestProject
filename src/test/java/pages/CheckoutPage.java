package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for multi-step Checkout (Information & Overview).
 */
public class CheckoutPage extends BasePage {
    // Step 1: User Information Locators
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");

    // Step 2: Overview Locators
    private final By finishButton = By.id("finish");

    // Step 3: Confirmation Locators
    private final By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Enter mailing details to continue to the checkout overview.
     */
    public void fillInformation(String firstName, String lastName, String postalCode) {
        writeText(firstNameInput, firstName);
        writeText(lastNameInput, lastName);
        writeText(postalCodeInput, postalCode);
        click(continueButton);
    }

    /**
     * Finish the purchase order.
     */
    public void clickFinish() {
        click(finishButton);
    }

    /**
     * Get the successful checkout confirmation text.
     */
    public String getCompleteHeaderText() {
        return readText(completeHeader);
    }
}
