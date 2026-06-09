package pages;

import java.time,Duration;
import org.openqa.selenum.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Construtor que passa o driver para frente
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Espera explícita de 10s
    }

    protected void abrirUrl(String url) {
        driver.get(url);
    }

    protected WebElement encontrarElemento(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void clicar(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void digitar(By locator, String texto) {
        WebElement elemento = encontrarElemento(locator);
        elemento.clear();
        elemento.sendKeys(texto);
    }

    protected String obterTexto(By locator) {
        return encontrarElemento(locator).getText();
    }

    protected boolean elementoEstaVisivel(By locator) {
        try {
            encontrarElemento(locator);
            return true;
            } catch (Exception e) 
                return false;    
           }
        }

    }

}