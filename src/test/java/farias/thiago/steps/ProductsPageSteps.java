package farias.thiago.steps;

import farias.thiago.base.TestContext;
import farias.thiago.pages.ProductsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductsPageSteps {
    ProductsPage productsPage;

    public ProductsPageSteps() {}

    public ProductsPageSteps(TestContext context) {
        this.productsPage = new ProductsPage(context.driver);
    }

    @When("I click on the order products filter")
    public void iClickOnTheOrderProductsFilter() {
        productsPage.clickOnOrderProducts();
    }

    @And("I select order by price")
    public void iSelectOrderByPrice() {
        productsPage.clickOnLowToHighPrice();
    }

    @Then("I validate the first product has lower price than the last one")
    public void iValidateTheFirstProductHasLowerPriceThanTheLastOne() {
        productsPage.checkInventoryList();
    }
}
