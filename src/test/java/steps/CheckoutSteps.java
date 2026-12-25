package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.CheckoutPage;
import utils.Driver;

public class CheckoutSteps {
    CheckoutPage checkoutPage = new CheckoutPage(Driver.getDriver());

    @When("The user enters {string} and {string} and {string} as customer information")
    public void typeCardInfo(String firstName,String lastName, String zip){
        checkoutPage.enterCustomerInfo(firstName,lastName,zip);
    }
    @When("The user completes the order")
    public void completeCheckout(){
        checkoutPage.finishOrder();
    }

    @Then("The confirmation message should be {string}")
    public void checkSuccessMessage(String successMessage){
        Assertions.assertEquals(successMessage,checkoutPage.getConfirmationMessage());
    }
}
