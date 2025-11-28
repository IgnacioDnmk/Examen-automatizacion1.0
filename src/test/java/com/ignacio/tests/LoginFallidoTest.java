package com.ignacio.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertTrue;

public class LoginFallidoTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void loginIncorrecto() throws InterruptedException {

        Thread.sleep(2000);

        // Ingreso de las credenciales incorrectas
        driver.findElement(By.name("username")).sendKeys("AdminX");
        driver.findElement(By.name("password")).sendKeys("123456789");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(2000);

        // Capturar mensaje de error
        String mensaje = driver.findElement(By.cssSelector("p.oxd-alert-content-text")).getText();

        // Validación
        assertTrue(mensaje.contains("Invalid credentials"));
    }

    @After
    public void tearDown() {
        if(driver != null){
            driver.quit();
        }
    }
}
