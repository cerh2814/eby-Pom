package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.LoginOutlinePage;
import pages.RegisterPage;

public class LoginOutlineStep {
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginOutlinePage loginOutlinePage;

    @Given("ingresado al browser")
    public void ingresado_al_browser() {
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        homePage.abrirPaginaPrincipal();
    }
    @When("click en registro")
    public void click_en_registro() {
        registerPage = new RegisterPage(driver);
        registerPage.btnRegistroClick();

    }
    @Then("pagina de registro")
    public void pagina_de_registro() {
        registerPage.assercionRegistro();

    }
    @Then("el usuario selecciona el tipo de documento {string}")
    public void el_usuario_selecciona_el_tipo_de_documento(String tipoDocValue) {
        loginOutlinePage = new LoginOutlinePage(driver);
        loginOutlinePage.seleccionarTipoDocumento(tipoDocValue);


    }


    @Then("el usuario registra su {string} {string}{string}{string}{string}{string}{string} {string}")
    public void el_usuario_registra_su(String NroDocumento, String Nombre, String ApellidoPaterno, String ApellidoMaterno, String Telefono, String Correo, String pass, String repass) {
        loginOutlinePage.ingresarRegistro(NroDocumento,Nombre,ApellidoPaterno,ApellidoMaterno,Telefono,Correo,pass,repass);

    }

    @Then("aceptar condiciones")
    public void aceptar_condiciones() {
        loginOutlinePage.aceptarCondiciones();


    }
    @Then("click en el boton registrar")
    public void click_en_el_boton_registrar() {
        loginOutlinePage.btnRegistrarClick();

    }
    @Then("validar que el usuario se haya registrado correctamente")
    public void validar_que_el_usuario_se_haya_registrado_correctamente() {
        loginOutlinePage.validarRegistroExitoso();

    }

    @Then("boton a editar")
    public void boton_a_editar() {
        loginOutlinePage.BtnEditClick();

    }



}
