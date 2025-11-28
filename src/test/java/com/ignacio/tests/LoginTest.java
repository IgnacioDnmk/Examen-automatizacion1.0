package com.ignacio.tests;

import com.ignacio.base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest extends BaseTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void loginCorrecto() throws InterruptedException {

        Thread.sleep(2000);

        // Asi se declaran las credenciales para que al entrar al sitio que usamos
        // se logea con las credenciales que dejamos dentro del KeysToSend:
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");

        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(2000);

        // Validación: la URL del dashboard
        String url = driver.getCurrentUrl();
        assert(url.contains("dashboard"));
    }

    @After
    public void tearDown() {
        if(driver != null){
            driver.quit();
        }
    }
}
