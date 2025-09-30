package farias.thiago.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductsPage {
    private final WebDriver driver;
    private final By orderFilterSelector = By.className("product_sort_container");
    private final By lowToHighPriceOption = By.xpath("//option[3]");
    private final By inventoryList = By.className("inventory_list");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickOnOrderProducts() {
        driver.findElement(orderFilterSelector).click();
    }

    public void clickOnLowToHighPrice() {
        driver.findElement(lowToHighPriceOption).click();
    }

    public void checkInventoryList() {
        WebElement element = driver.findElement(inventoryList);
        System.out.println(element.getText());
    }
}
