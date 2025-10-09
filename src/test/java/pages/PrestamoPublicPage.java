package pages;

import common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PrestamoPublicPage extends BasePage {
    public PrestamoPublicPage(WebDriver driver){
        super(driver);
    }

    public void ingresarDni(String DNI){
        WebElement prestamoPublic = driver.findElement(By.id("document"));
        prestamoPublic.sendKeys(DNI);
    }
    public  void ingresarCorreo(String correo){
        WebElement mail = driver.findElement(By.id("email"));
        mail.sendKeys(correo);
    }
}
