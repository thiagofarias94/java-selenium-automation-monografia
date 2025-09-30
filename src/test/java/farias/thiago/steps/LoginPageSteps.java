package farias.thiago.steps;

import farias.thiago.base.TestContext;
import farias.thiago.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPageSteps {
    private static final Logger log = LoggerFactory.getLogger(LoginPageSteps.class);
    private LoginPage loginPage;

    public LoginPageSteps() {}

    public LoginPageSteps(TestContext context) {
        this.loginPage = new LoginPage(context.driver);
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        String website = "https://www.saucedemo.com/";
        loginPage.navigateTo(website);
    }

    @And("I fill the username with {string}")
    public void fillUsernameWith(String arg) {
        loginPage.fillInputUsername(arg);
    }

    @And("I fill the password with {string}")
    public void fillPasswordWith(String arg) {
        loginPage.fillInputPassword(arg);
    }

    @And("I click on the login button")
    public void iClickOnTheLoginButton() {
        loginPage.clickLoginButton();
    }
}
