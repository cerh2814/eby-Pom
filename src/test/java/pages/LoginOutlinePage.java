package pages;

import common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class LoginOutlinePage extends BasePage {
    public LoginOutlinePage(WebDriver driver) {
        super(driver);
    }

    public void seleccionarTipoDocumento(String tipoDocValue) {
        WebElement seletipo = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[1]/div/div/div/div/form/div[1]/div[2]/select"));
        Select select = new Select(seletipo);
        select.selectByValue(tipoDocValue);
    }

    public void ingresarRegistro(String NroDocumento, String Nombre, String ApellidoPaterno, String ApellidoMaterno, String Telefono,String Correo, String pass, String repass) {
        WebElement NroDocument = driver.findElement(By.id("document"));
        NroDocument.sendKeys(NroDocumento);
        WebElement name = driver.findElement(By.id("name"));
        name.sendKeys(Nombre);
        WebElement lastname = driver.findElement(By.id("paternalLastName"));
        lastname.sendKeys(ApellidoPaterno);
        WebElement MotherlasName = driver.findElement(By.id("maternalLastName"));
        MotherlasName.sendKeys(ApellidoMaterno);
        WebElement phone = driver.findElement(By.id("phone"));
        phone.sendKeys(Telefono);
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys(Correo);
        WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
        password.sendKeys(pass);
        WebElement repassword = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[1]/div/div/div/div/form/div[9]/div[2]/input"));
        repassword.sendKeys(repass);

    }

    public void aceptarCondiciones() {
        WebElement checkBox = driver.findElement(By.id("aceptTerms"));
        checkBox.click();
    }

    public void btnRegistrarClick() {
        WebElement btnRegistrar = driver.findElement(By.linkText("Continuar"));
        btnRegistrar.click();
    }

    public void validarRegistroExitoso() {
        WebElement mensajeExito = driver.findElement(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/main/div/div[2]/div/div[1]/div/span"));
        if (mensajeExito.isDisplayed()) {
            System.out.println("Por favor verifica que todos tus datos son correctos.");
        }
    }

    public void BtnEditClick() {
        WebElement btnEdit = driver.findElement(By.className("//span[@class='btn-edit']"));
        btnEdit.click();
    }
}
