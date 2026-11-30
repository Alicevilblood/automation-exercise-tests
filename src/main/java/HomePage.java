import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final By loggedInText = By.xpath("//a[contains(text(), 'Logged in as')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoggedInVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInText)).isDisplayed();
    }
}

