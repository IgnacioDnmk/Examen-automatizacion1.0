package com.ignacio.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

@RunWith(Parameterized.class)
public class CrearEmpleadoParametrizadoTest {

    private WebDriver driver;

    //  parametros
    @Parameterized.Parameter(0)
    public String firstName;

    @Parameterized.Parameter(1)
    public String middleName;

    @Parameterized.Parameter(2)
    public String lastName;

    // Datos de prueba
    @Parameterized.Parameters(name = "Empleado: {0} {1} {2}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Raul", "Enrique", "Dinamarca"},
                {"Carolina", "Andrea", "Dinamarca"},
                {"Antonella", "Pascale", "Olivares"}
        });
    }

    // setup
    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void crearEmpleado_parametrizado() throws Exception {

        Thread.sleep(2000);

        // login
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(2000);

        // menu pim
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement pimMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(@href,'viewPimModule')]")
                )
        );
        pimMenu.click();

        Thread.sleep(1500);

        // Agregar persona
        driver.findElement(By.xpath("//a[text()='Add Employee']")).click();

        Thread.sleep(1500);

        driver.findElement(By.name("firstName")).sendKeys(firstName);
        driver.findElement(By.name("middleName")).sendKeys(middleName);
        driver.findElement(By.name("lastName")).sendKeys(lastName);

        Thread.sleep(1000);

        // boton guardar
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // aqui hacemos la validacion con el Wait

    }


    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
