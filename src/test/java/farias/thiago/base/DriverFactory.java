package farias.thiago.base;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private TestContext context;

    // 1. Construtor Zero-Argumento do PicoContainer (Injeção de Dependência)
    // O PicoContainer injeta automaticamente o objeto 'context'
    public DriverFactory(TestContext context) {
        this.context = context;
    }

    // Roda antes de cada Cenário
    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();

        context.driver = new ChromeDriver();
        context.driver.manage().window().maximize();
    }

    @After
    public void teardown() {
        if (context.driver != null) {
            context.driver.quit();
        }
    }
}
