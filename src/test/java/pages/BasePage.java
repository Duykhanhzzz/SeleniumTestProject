package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * BasePage encapsulates common WebDriver operations and explicit waits.
 * This ensures all page interactions are reliable and prevents flaky tests.
 */
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Wait for an element to be visible and click it.
     */
    protected void click(By locator) {
        waitForVisibility(locator).click();
    }

    /**
     * Clear existing text and write new text into an input field.
     */
    protected void writeText(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Read the visible text of an element.
     */
    protected String readText(By locator) {
        return waitForVisibility(locator).getText();
    }

    /**
     * Explicit wait helper to ensure element visibility.
     */
    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
