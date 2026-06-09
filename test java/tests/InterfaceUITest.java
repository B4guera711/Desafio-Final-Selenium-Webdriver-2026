package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages. DashboardPage;

public class InterfaceUITest {
    private Webdriver driver;
    private DashboardPage dashboardPage;
}

@BeforeEach
public void setUp() {
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    dashboardPage = new DashboardPage(driver);
    driver.get("https://sua-aplicacao.com/dashboard");
}

@Test
public void testComportamentoDoMenuLateralEDobotaoPremium();{
    Assertions.assertTrue(dashboardPage.botaoPremiumEstaAtivo(),
        "Erro de UI: O botão Premium deveria estar habilidado para este usuário. ");

    dashboardPage.alternarMenuLateral();

    Assertions.assertTrue(DashboardPage.menyLateralEstaExpandido(),
        "Erro de UI: O menu lateral não expandiu após o clique.");

}

@AfterEach 
public void tearDown(){
    if (driver != null) {
        driver.quit();
    }
}