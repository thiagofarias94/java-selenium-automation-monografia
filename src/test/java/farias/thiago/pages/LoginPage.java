package farias.thiago.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    public void fillInputUsername(String text) {
        driver.findElement(usernameInput).sendKeys(text);
    }

    public void fillInputPassword(String text) {
        driver.findElement(passwordInput).sendKeys(text);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
}
