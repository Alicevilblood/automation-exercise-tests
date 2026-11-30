import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    @BeforeEach
    void openLoginPage() {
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

    @Test
    void loginWithCorrectCredentialsTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Alice.test.fox@gmail.com", "12345Test");

        HomePage homePage = new HomePage(driver);
        assertTrue(homePage.isLoggedInVisible());
    }
}
