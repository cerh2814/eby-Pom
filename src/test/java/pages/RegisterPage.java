package pages;

import common.BasePage;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterPage extends BasePage {
    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void btnRegistroClick() {
        WebElement register = driver.findElement(By.xpath("//*[@id=\"nav-main\"]/div[1]/button"));
        register.click();
    }

    public void assercionRegistro(){
        String actualurl= driver.getCurrentUrl();
        String expectedurl="https://public.test.prestamype.com/registro";
        Assert.assertEquals(expectedurl,actualurl);
        if (expectedurl.equals(actualurl)){
            System.out.println("La pagina de registro se muestra correctamente");
    }
    }

    public void selectTipoDocumento() {
        WebElement seletipo = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[1]/div/div/div/div/form/div[1]/div[2]/select"));
        seletipo.click();
        WebElement dni = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[1]/div/div/div/div/form/div[1]/div[2]/select"));
        dni.click();
    }

    public void selectTipoDocumentoCE() throws InterruptedException {
        WebElement seletipo = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[1]/div/div/div/div/form/div[1]/div[2]/select"));
        seletipo.click();
        Thread.sleep(200);
        WebElement ce = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[1]/div/div/div/div/form/div[1]/div[2]/select/option[2]"));
        ce.click();
    }

    public void selectTipoDocumentoPasaporte() throws InterruptedException {
        WebElement seletipo = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[1]/div/div/div/div/form/div[1]/div[2]/select"));
        seletipo.click();
        Thread.sleep(200);
        WebElement ce = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[1]/div/div/div/div/form/div[1]/div[2]/select/option[3]"));
        ce.click();
    }

}
