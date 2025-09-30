package farias.thiago.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class MainPage {
    private final WebDriver driver;
    private final By searchBar = By.xpath("//*[@title='Pesquisar']");
    private final By searchButton = By.xpath("//*[@name='btnK']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    public void searchFor(String text) {
        driver.findElement(searchBar).sendKeys(text);
    }

    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }

}
