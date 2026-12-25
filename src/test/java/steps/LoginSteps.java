package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.ConfigReader;
import utils.Driver;

public class LoginSteps{
    LoginPage lgnPage;

    @Given("The user is on the login page")
    public void openLoginPage(){
        lgnPage = new LoginPage(Driver.getDriver());
        Driver.getDriver().get(ConfigReader.get("url"));
    }
    @When("The user logs in with {string} and {string}")
    public void login(String user,String pass){
        lgnPage.login(user,pass);
    }
    @Then("The products page should be displayed")
    public void verifyProductsPage(){
        Assertions.assertTrue(Driver.getDriver().getCurrentUrl().contains("inventory"));
    }
    @Then("The error message should contain {string}")
    public void verifyErrorMessage(String error){
        Assertions.assertTrue(lgnPage.getErrorMessage().contains(error));
    }

}