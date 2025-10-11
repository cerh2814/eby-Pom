package pages;

import common.BasePage;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FinanciamientoPage extends BasePage {

    public FinanciamientoPage(WebDriver driver) {
        super(driver);
    }

    public void clickPrecalificaAhora() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement financiamientobtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='nav-item-label']")));
        financiamientobtn.click();

    }
    public void btnprestamo(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement prestamos = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"nav-main\"]/nav/ul/li[1]/ul/li/div/ul[1]/li/ul/li[1]/a/div/div[2]/h4")));
        prestamos.click();
    }
    public void editmont() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement monto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("amount")));
        monto.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
        monto.sendKeys("5000");
    }

    public void changedolar(){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement dolar = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/section[1]/div/div[2]/div/div/div/div/div/div/div/div[1]/div[1]/button[2]")));
        dolar.click();

    }

    public void precalificaAhora() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement precalificaBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"__layout\"]/div/div[2]/section/section[1]/div/div[2]/div/div/div/div/div/div/button")));
        precalificaBtn.click();
    }

    public void ingresardatos(String dni, String email, String telefono, String otrotelefono) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dniField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("document")));
        dniField.sendKeys("85785555");

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        emailField.sendKeys("uno@yopmail.com");

        WebElement telefonoField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("phone")));
        telefonoField.sendKeys("855555555");

        WebElement otrotelefonoField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("phone_second")));
        otrotelefonoField.sendKeys("855555555");


    }



}
