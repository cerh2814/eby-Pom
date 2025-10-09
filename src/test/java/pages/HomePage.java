package pages;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void abrirPaginaPrincipal() {

        driver.get("https://public.test.prestamype.com");
    }

    public void refrescarPagina() {
        driver.navigate().refresh();
    }

    public void retrocederPagina() {
        driver.navigate().back();
    }


}



