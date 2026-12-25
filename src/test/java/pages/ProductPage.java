package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ProductPage extends BasePage {
    By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    By removeButton = By.id("remove-sauce-labs-backpack");
    By cartBadge = By.cssSelector("[data-test=shopping-cart-badge]");

    public ProductPage(WebDriver driver) {
        super(driver);
    }
    public void addToCart() {
        click(addToCartButton);
    }
    public void removeFromCart() {
        click(removeButton);
    }
    public String getCartCount(){
        return getText(cartBadge);
    }
    public Boolean isCartEmpty(){
       return driver.findElements(cartBadge).isEmpty();
    }
}
