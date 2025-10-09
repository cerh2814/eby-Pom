package stepdefinitions;

import common.BasePage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;

public class HomeStep  {
    private WebDriver driver;
    private HomePage homePage;

    @Given("el navegador en la página principal")
    public void abrirNavegador() {
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        homePage.abrirPaginaPrincipal();
    }

    @When("El usuario refresca la página")
    public void refrescarPagina() {
        homePage.refrescarPagina();
    }

    @And("El usuario retrocede en el navegador")
    public void retrocederPagina() {
        homePage.retrocederPagina();
    }

    @Then("El usuario cierra el navegador")
    public void cerrarNavegador() {
        driver.quit();
    }

}


