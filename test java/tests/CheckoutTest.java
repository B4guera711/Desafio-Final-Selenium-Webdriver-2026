package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.CheckoutPage;

@BeforeEach
public void setUp() {
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    checkoutPage = new CheckoutPage(driver);

    driver.get("https://sua-aplicacao.com/checkout");

}

@Test
public void testFluxoCriticoCompraComCupom(){
    checkoutPage.aplicarCupomDeDesconto("DESCONTO10");

    String precoComDesconto = checkoutPage.obterPrecoTotal();
    Assertions.assertNotEquals("R$ 100,00",precoComDesconto, "Erro: O cupom não alterou o valor total!");

    checkoutPage.finalizarPedido();


    Assertions.assertTrue(checkoutPage.pedidoFoiConfirmado(),
        "Erro: A tela de confirmação de pedido (Obrigado) não apareceu.");


   @AfterEach
   public void tearDown(){
    if (driver != null) {
        driver.quit();
    }
   }
