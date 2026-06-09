package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions; // Import essencial para as validações

import org.openqa.Selenium.WebDriver;
import org.openqa.Selenium.chrome.ChromeDriver;

import pages.LoginPage;
import pages.DashboardPage; 

public class AutenticacaoTest {
    private Webdriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
}

    @BeforeEach
    public void setUp() {
        // Inicializa o browser antes de cada teste
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
    }

    @Test
    public void testLoginComSucesso() {
        //1. Ação
        loginPage.irParaPagina();
        loginPage.realizarLogin("usuario@teste.com", "Senha123");

        //2. Validações 
        //Validando se o botão de logout aparece na dashboard
        Assertions.assertTrue(dashboardPage.botaoLogoutVisivel(),
           "Erro: O botão de logout não apareceu. O login falhou!");

    }   

    @Test
    public void testLoginComSenhaInvalida(){
        //1. Ação
        loginPage.irParaPagina();
        loginPage.realizarLogin("usuario@teste.com", "SenhaErrada");

        // 2. Validação de Interface (Texto)
        String erroEsperado ="Usuário ou senha incorretos.";
        String erroReal = loginPage.obterTextoErro();

        // Verificação se os textos são exatamente iguais
        Assertions.assertEquals(erroEsperado, erroReal,
            "Erro: A mensagem de alerta exibida na UI está incorreta!");
        }   

        @AfterEach
        public void tearDown() {
            // Fecha o navegador após cada teste
            if(driver !=null) {
                driver.quit();
            }
        } 
    }