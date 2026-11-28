import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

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

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
