package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.ProductPage;
import utils.Driver;

public class ProductSteps {
ProductPage prdPage = new ProductPage(Driver.getDriver());

    @When("The user adds the product to the cart")
    public void addProductToCart(){
        prdPage.addToCart();
    }
    @When("The user removes the product from the cart")
    public void removeProductFromCart(){
        prdPage.removeFromCart();
    }

    @Then("The cart should contain {string} item")
    public void verifyCartCount(String count){
        Assertions.assertEquals(count, prdPage.getCartCount());
    }

    @Then("The cart should be empty")
    public void verifyCartIsEmpty(){
        Assertions.assertTrue(prdPage.isCartEmpty());
    }
}