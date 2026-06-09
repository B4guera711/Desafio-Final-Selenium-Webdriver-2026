package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.CadastroPage;

public class CadastroTest{
    private Webdriver driver;
    private CadastroPage cadastroPage;
}

@BeforeEach
public void setUp(){
    driver = new ChromeDriver();
    driver.manage(). window().maximize();
    cadastroPage = new CadastroPage(driver);

    driver.ger("https://suaaplicacao.com/cadastro");
}

@Test
public void testCadastroComSucesso(){
    cadastroPage.preencherFormulario("Fulano de Tal", "fulano@email.com", "Senha@123", "Brasil");
    cadastroPage.enviarCadastro();

    String mensagemEsperada = "Cadastro realizado com sucesso!";
    String mensagemReal = cadastroPage.obterMensagemSucesso();

    Assertions.assertEquals(mensagemEsperada, mensagemReal,
        "Erro: A mensagem de sucesso após o cadastro não foi exibida corretamente.");

}

@AfterEach
public void teaDown(){
    if (driver != null) {
        driver.quit();
    }
}

