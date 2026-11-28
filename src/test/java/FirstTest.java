import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FirstTest {
    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.get("https://automationexercise.com");
    }

    @Test
    void homePageTitleTest() {

        String title = driver.getTitle();
        assertEquals("Automation Exercise", title);
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
