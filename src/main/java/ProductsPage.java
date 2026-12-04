import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage {
    private final WebDriver driver;
    private final By viewCartLink = By.xpath("//u[text()='View Cart']");
    private final By continueShoppingButton = By.xpath("//button[text()='Continue Shopping']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addToCart(int productId) {
        By addToCartButton = By.cssSelector("[data-product-id='" + productId + "']");
        WebElement button = driver.findElement(addToCartButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public void openCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
    }

    public void clickContinueShopping() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
    }
}
