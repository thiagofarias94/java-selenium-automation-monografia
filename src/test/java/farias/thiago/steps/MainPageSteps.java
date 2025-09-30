package farias.thiago.steps;

import farias.thiago.base.DriverFactory;
import farias.thiago.base.TestContext;
import farias.thiago.pages.MainPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MainPageSteps {
    private MainPage mainPage;
    private TestContext context;

    public  MainPageSteps() {}

    public MainPageSteps(TestContext context) {
        this.context = context;
        this.mainPage = new MainPage(context.driver);
    }

    @Given("I am on the main page")
    public void i_am_on_the_main_page() {
        mainPage.navigateTo("https://www.google.com/");
    }

    @When("I fill the search bar with {string}")
    public void iFillTheWith(String arg) {
        mainPage.searchFor(arg);
    }

    @And("I click on the search button")
    public void iClickOnThe() {
        mainPage.clickSearchButton();
    }

    @Then("I check the result list")
    public void iCheckTheResultList() {
    }
}
