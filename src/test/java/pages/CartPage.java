package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
By cartLink = By.cssSelector("[data-test=shopping-cart-link]");
By checkoutButton = By.id("checkout");
    public CartPage(WebDriver driver) {
        super(driver);
    }
    public void openCart(){
        click(cartLink);
    }
    public void proceedToCheckout(){
        click(checkoutButton);
    }
}
