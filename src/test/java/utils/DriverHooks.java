package utils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class DriverHooks {
    @Before
    public void setUp() {
        DriverManager.createDriver();
        WebDriver driver = DriverManager.getDriver();
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
