package pages;

import common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class PrecalificaPage extends BasePage{//definir el objeto
    public PrecalificaPage(WebDriver driver) {
        super(driver);
    }

    public void precalificacion() throws InterruptedException {
        Thread.sleep(12);
        System.out.println("entro al step de precalificar");
        WebElement precalifica = driver.findElement(By.cssSelector("#__layout > div > div:nth-child(2) > section > section.banner > div > div.banner-sideB > div > div > div > div > div > div > button"));
        precalifica.sendKeys(Keys.ENTER);
        Thread.sleep(100);

    }

}
