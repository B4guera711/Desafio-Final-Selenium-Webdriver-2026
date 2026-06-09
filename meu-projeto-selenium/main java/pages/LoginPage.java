package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Locators
    private By campoEmail = By.id("email");
    private By campoSenha = By.id("password");
    private By botaoEntrar = By.cssSelector("button[type='submit']");
    private By mensagemErro = By.cssSelector(".alert-danger");

    private String url = "htpps://sua-aplicacao.com/login";

    public LoginPage(WebDriver driver) {
        super(driver); // Passa o driver para o BasePage
    }

    public void irParaPagina() {
        abrirUrl(this.url);
   }

   public void realizarLogin(String email, String senha) {
    digitar(campoEmail, email);
    digitar(campoSenha, senha);
    clicar(botaoEntrar);
   }

   public String obterTextoErro() {
    return obterTexto(mensagemErro);
   }
}