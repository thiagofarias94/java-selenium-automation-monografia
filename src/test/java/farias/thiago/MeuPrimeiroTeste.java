package farias.thiago;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Herda a configuração do browser da classe BaseTest
public class MeuPrimeiroTeste extends BaseTest {

    @Test
    void verificarTituloGoogle() {
        // 1. Navega para a URL
        driver.get("https://www.google.com");

        // 2. Captura o título da página
        String titulo = driver.getTitle();

        // 3. Faz a asserção (verificação)
        assertTrue(titulo.contains("Google"), "O título da página não contém 'Google'");
    }
}