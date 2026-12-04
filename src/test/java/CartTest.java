import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartTest extends BaseTest {
    @BeforeEach
    void openProductsPage() {
        driver.get("https://automationexercise.com/products");
    }

    @Test
    void addProductToCartTest() {
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addToCart(3);
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        assertTrue(cartPage.isProductVisible("Sleeveless Dress"));
    }

    @Test
    void addTwoProductsToCartTest() {
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addToCart(3);
        productsPage.clickContinueShopping();
        productsPage.addToCart(1);
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        assertTrue(cartPage.isProductVisible("Sleeveless Dress"));
        assertTrue(cartPage.isProductVisible("Blue Top"));
    }
}
