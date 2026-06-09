package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages. PerfilPage;

public class RegressaoTest {
    private WebDriver driver;
    private PerfilPage perfilPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        perfilPage = new PerfilPage(driver);
        driver.get("https://sua-aplicacao.com/perfil");
    }

    @Test
    public void testRegressaoEditarBiografiaDoUsuario();{
        String novaBio = "Desenolvedor de Software focado em automoção.";

        perfilPage.atualizarBiograia(novaBio);

        Assertions.assertTrue(perfilPage.mensagemSalvoSucessoVisivel(),
            "Erro: O alerta de 'Salvo com sucesso' não apareceu");

       driver.navigate().refresh();

       String textoAtualNoCampo = perfilPage.obterValorCampoBiografia();
       Assertions.assertEquals(novaBio, textoAtualNoCampo,
        "Erro de Regressão: A biografia mudou ou não foi salva após atualizar a página.");     
    }

    @AfterEeach 
    public void tearDown(){
        if (driver !=null) {
            driver.quit();
        }
    }







}


