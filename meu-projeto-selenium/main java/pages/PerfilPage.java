package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PerfilPage extends BasePage {
    private By campoBiografia = By.id("user-bio");
    private By botaoSalvarPerfil = By.id("save-profile-btn");
    private By mensagemFeedback = By.id("toast-notification");

    public PerfilPage(WebDriver driver){
        super(driver);
    }

    public void atualizarBiografia(String novaBio) {
        digitar(campoBiografia, novaBio);
        clicar(botaoSalvarPerfil);
    }

    public boolean mensagem SalvoSucessoVisivel(){
        return elementoEstaVisivel(mensagemFeedback);
    }

    public String obterValorCampoBiografia(){
        return encontrarElemento(campoBiografia).getAttribute("value");{

        }
    }







}   