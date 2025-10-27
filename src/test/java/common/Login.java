package common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {


    public static  void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://public.test.prestamype.com/");
        driver.manage().window().maximize();
        String producto = "Iniciar sesión";
        //By = By.xpath("//span[contains(@class,'nav-item-label') and normalize-space(text())='" + producto + "']");
        driver.findElement(By.xpath("//a[@class='btn-login btn-primary-outline --bold-500' and normalize-space(text())='Iniciar sesión']")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("login-email")).sendKeys("tres@yopmail.com");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"login-password\"]/input")).sendKeys("Test1234");
        driver.findElement(By.xpath("//span[normalize-space(text())='Iniciar sesión']")).click();
        Thread.sleep(5000);
        //driver.findElement(By.xpath(("swal2-content"))).getText().equals("Inicio de sesión exitoso");
        System.out.println((driver.findElement(By.className("swal2-content")).getText()).equals("Usuario no existe"));


    }
}
