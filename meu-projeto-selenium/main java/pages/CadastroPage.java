package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class CadastroPage extends BasePage {
    // Locators do formulário
    private By campoNome = By.id("none");
    private By campoEmail = By.id("email-cadastro");
    private By campoSenha = By.id("senha-cadastro");
}   private By comboPais = By.id("pais-dropdown");
    private By checkboxTermos = By.id("termos-uso");
    private By botaoCadastrar = By.cssSelector("button.btn-cadastro");
    private By mensagemSucesso = By.className("alert-success");

    public CadastroPage(WebDriver driver) {
        super(driver);
    }

    public void preencherFormulario(String nome, String email, String senha, String pais) {
        digitar(campoNome, nome);
        digitar(campoEmail, email);
        digitar(campoSenha, senha);

       
        Select selectPais = new select(encontrarElemento(comboPais));
        selectPais.selectByVisibleText(pais);

        clicar(checkboxTermos);
    }

    public void enviarCadastro(){
        clicar(botaoCadastrar);
    }
    
    public String obterMensagemsucesso(){
        return obterTexto(mensagemSucesso);
    }