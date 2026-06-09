package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    private By botaoLogout = By.id("logout-button");
    private By menuLateral = By.id("sidebar");
    private By botaoAlternarMenu = By.id("toggle-sidebar");
    private By botaoPremium = By.className("btn-premium");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void alternarMenuLateral(){
        clicar(botaoAlternarMenu);
    }

    public boolean botaoLogoutVisivel(){
        return elementoEstaVisivel(botaoLogout);
    }

    public boolean menuLateralEstaExpandido(){
        String classesDoMenu = encontrarElemento(menuLateral).getAttribute("class");
        return classesDoMenu.contains("active") || classesDoMenu.contains("expanded");

    }

    public boolean botaoPremiumEstaAtivo(){
        return encontrarElemento(botaoPremium).isEnabled();
    }
    
}