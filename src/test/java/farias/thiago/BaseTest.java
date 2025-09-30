package farias.thiago;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setup() {
        // 1. Configura o driver automaticamente com WebDriverManager
        WebDriverManager.chromedriver().setup();

        // 2. Inicializa o objeto WebDriver
        driver = new ChromeDriver();

        // 3. Maximiza a janela e define um tempo de espera implícito
        driver.manage().window().maximize();
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // Opcional
    }

    @AfterEach
    public void teardown() {
        // Encerra a sessão do navegador após cada teste
        if (driver != null) {
            driver.quit();
        }
    }
}