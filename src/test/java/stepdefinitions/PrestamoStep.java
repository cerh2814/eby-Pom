package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.PrestamoPublicPage;

public class PrestamoStep {
    private WebDriver driver;
    private PrestamoStep a;
    private HomePage homePage;
    private PrestamoPublicPage prestamopublicpage;


    @Given("el usuario accede al formulario de solicitud de préstamo")
    public void el_usuario_accede_al_formulario_de_solicitud_de_préstamo() {
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        homePage.abrirPaginaPrincipal();
        homePage.windowMaximize();
        driver.navigate().to("https://public.test.prestamype.com/prestamos/precalificacion?amount=50000&currency=PEN&t=1759976101430&step=step1");


    }
    @When("el usuario ingresa el {string}")
    public void el_usuario_ingresa_el(String DNI) {
        prestamopublicpage = new PrestamoPublicPage(driver);
        prestamopublicpage.ingresarDni(DNI);

    }
    @When("el usuario ingresa el correo  {string}")
    public void el_usuario_ingresa_el_correo(String correo) {
        prestamopublicpage.ingresarCorreo(correo);

    }

}
