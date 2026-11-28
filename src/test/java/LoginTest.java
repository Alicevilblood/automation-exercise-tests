import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {
    WebDriver driver;

    @BeforeEach
    void serUp() {
        driver = new ChromeDriver();
        driver.get("https://automationexercise.com/login");
    }

    @Test
    void loginWithIncorrectCredentialsTest() {
        driver.findElement(By.cssSelector("[data-qa='login-email']")).sendKeys("wrong@test.com");
        driver.findElement(By.cssSelector("[data-qa='login-password']")).sendKeys("12345");
        driver.findElement(By.cssSelector("[data-qa='login-button']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[text()='Your email or password is incorrect!']")));
        assertTrue(error.isDisplayed());
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
