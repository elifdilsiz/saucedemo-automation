package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    By firstNameInput = By.id("first-name");
    By lastNameInput = By.id("last-name");
    By zipInput = By.id("postal-code");
    By continueButton = By.id("continue");
    By finishButton = By.id("finish");
    By confirmationMessage = By.cssSelector("[data-test=complete-header]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void enterCustomerInfo(String firstName, String lastName, String zipCode) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(zipInput, zipCode);
        click(continueButton);
    }

    public void finishOrder() {
        click(finishButton);
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

}
