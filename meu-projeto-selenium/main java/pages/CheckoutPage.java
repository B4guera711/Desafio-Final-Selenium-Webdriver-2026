package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private By campoCupom = By.name("coupon");
}   private By botaoAplicarCupom = By.id("apply-coupon-btn");
    private By resumoPrecoTotal = By.cssSelector(".total-price");
    private By botaoFinalizarCompra = By.id("finish-order");
    private By textoConfirmacaoPedido = By.xpath("//h2[contains(text(), 'Obrigado')]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void aplicarCupomDeDesconto(String cupom) {
        digitar(campoCupom, cupom);
        clicar(botaoAplicarCupom);
    }

    public void finalizarPedido(){
        clicar(botaoFinalizarCompra);
            
    }

    public String obterPrecoTotal(){
        return obterTexto(resumoPrecoTotal);
    }

    public boolean pedidoFoiConfirmado(){
        return elementoEstaVisivel(textoConfirmacaoPedido);
    }
}    