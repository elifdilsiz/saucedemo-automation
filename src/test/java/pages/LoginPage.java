package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
    By userName = By.id("user-name");
    By password = By.id("password");
    By btnLogin = By.id("login-button");
    By error = By.cssSelector("[data-test=error]");

    public LoginPage(WebDriver driver){
        super(driver);
    }
    public void login(String user,String pass){
        type(userName,user);
        type(password,pass);
        click(btnLogin);
    }
    public String getErrorMessage(){
      return getText(error);
    }
}