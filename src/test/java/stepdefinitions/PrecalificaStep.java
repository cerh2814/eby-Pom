package stepdefinitions;

import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.*;

public class PrecalificaStep {
    private WebDriver driver;
    private PrecalificaPage precalificapage;

    @Then("btnprecalificar")
    public void btnprecalificar() throws InterruptedException {
        precalificapage  = new PrecalificaPage(driver);
        precalificapage.precalificacion();



    }

}
