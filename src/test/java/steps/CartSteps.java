package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BasePage;
import pages.CartPage;
import pages.ProductPage;
import utils.Driver;

public class CartSteps {

    CartPage cartPage = new CartPage(Driver.getDriver());
    @Given("The user opens the cart")
    public void openCartScreen(){
        cartPage.openCart();
    }
    @When("The user proceeds to checkout")
    public void proceedToCheckout(){
        cartPage.proceedToCheckout();
    }



}
