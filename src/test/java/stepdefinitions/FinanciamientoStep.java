package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.FinanciamientoPage;
import pages.HomePage;

import java.time.Duration;

public class FinanciamientoStep {
    private WebDriver driver;
    private HomePage homePage;
    private FinanciamientoPage finan;


    @Given("ingresar al browser")
    public void ingresar_al_browser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        homePage = new HomePage(driver);
        homePage.abrirPaginaPrincipal();
        homePage.windowMaximize();
    }
    @When("select la opcion financiamiento")
    public void select_la_opcion_financiamiento()
    {

        finan = new FinanciamientoPage(driver);
        finan.clickPrecalificaAhora();

    }
    @Then("click en precalifica ahora")
    public void click_en_precalifica_ahora() {

        finan.btnprestamo();

    }
    @Then("edita monto en soles")
    public void edita_monto_en_soles() throws InterruptedException {
        finan.editmont();


    }
    @Then("edita monto en dolares")
    public void edita_monto_en_dolares() throws InterruptedException {
        finan.changedolar();
        finan.editmont();
    }
    @Then("precalifica ahora")
    public void precalifica_ahora() {
       finan.precalificaAhora();
    }

    @Then("ingresar {string}, {string}, {string}, {string}")
    public void ingresar(String dni, String email, String telefono, String otrotelefono) {
        finan.ingresardatos(dni,email,telefono,otrotelefono);

    }





}
