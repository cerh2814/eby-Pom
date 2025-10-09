package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.RegisterPage;

public class RegisterStep {
    //instanciando las clases
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;

    @Given("que he ingresado al browser")
    public void que_he_ingresado_al_browser() {
        //creando objetos
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        homePage.abrirPaginaPrincipal();
    }
    @When("realizar click en registro")
    public void realizar_click_en_registro() {
        registerPage = new RegisterPage(driver);
        registerPage.btnRegistroClick();

    }
    @Then("se muestra la pagina de registro")
    public void se_muestra_la_pagina_de_registro() {
        registerPage.assercionRegistro();


    }
    @Then("Select tipo de documento")
    public void select_tipo_de_documento() {
        registerPage.selectTipoDocumento();


    }
    @Then("Select tipo de documento ce")
    public void select_tipo_de_documento_ce() throws InterruptedException {
        registerPage.selectTipoDocumentoCE();
    }
    @Then("Select tipo de documento pasaporte")
    public void select_tipo_de_documento_pasaporte() throws InterruptedException {
       registerPage.selectTipoDocumentoPasaporte();
    }


}
