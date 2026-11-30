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
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong@test.com", "12345");
        assertTrue(loginPage.isErrorVisible());
    }

    @Test
    void loginHeaderIsVisibleTest() {
        LoginPage loginPage = new LoginPage(driver);
        assertTrue(loginPage.isHeaderVisible());
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
