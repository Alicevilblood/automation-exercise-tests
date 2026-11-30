import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FirstTest extends BaseTest {
    
    @Test
    void homePageTitleTest() {
        String title = driver.getTitle();
        assertEquals("Automation Exercise", title);
    }
}
