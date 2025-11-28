package com.ignacio.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class CrearEmpleadoTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        // wait de hasta 15s
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void crearEmpleado() {
        try {
            // ===== LOGIN =====
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
            driver.findElement(By.name("password")).sendKeys("admin123");
            // click login
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))).click();

            // espera que el dashboard esté visible
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/dashboard"),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Dashboard') or contains(text(),'dashboard')]"))
            ));

            //  IR A PIM donde se puede agregar el usuario
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM' or .='PIM']"))).click();

            // esperamos que la vista PIM esté visible
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[contains(.,'PIM')]")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Add') or contains(.,'ADD')]")),
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href*='addEmployee']"))
            ));

            // click en  "Add" para agregar
            boolean clickedAdd = false;
            By[] addCandidates = new By[] {
                    By.cssSelector("a[href*='addEmployee']"),
                    By.xpath("//button[contains(.,'Add')]"),
                    By.xpath("//a[normalize-space()='Add']"),
                    By.xpath("//a[contains(.,'Add') and contains(@class,'oxd-button')]")
            };

            for (By sel : addCandidates) {
                try {
                    WebElement el = wait.until(ExpectedConditions.elementToBeClickable(sel));
                    el.click();
                    clickedAdd = true;
                    break;
                } catch (Exception ignored) {
                    // intentar siguiente selector
                }
            }

            if (!clickedAdd) {
                // último recurso: abrir URL directa del Add Employee (funciona en la demo)
                driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/pim/addEmployee");
                // esperar que el formulario aparezca
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
            }

            //  completa los campos de agregar usuario
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName"))).sendKeys("Ignacio");
            driver.findElement(By.name("middleName")).sendKeys("Andres");
            driver.findElement(By.name("lastName")).sendKeys("Dinamarca");

            //  guardar usuario
            By[] saveCandidates = new By[] {
                    By.cssSelector("button[type='submit']"),
                    By.xpath("//button[normalize-space()='Save']"),
                    By.xpath("//button[contains(.,'Save')]")
            };
            boolean clickedSave = false;
            for (By sel : saveCandidates) {
                try {
                    WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(sel));
                    saveBtn.click();
                    clickedSave = true;
                    break;
                } catch (Exception ignored) {}
            }

            if (!clickedSave) {
                throw new RuntimeException("No se encontró botón Save/clickable");
            }

            // Esperar a que aparezca la sección Personal Details o un campo identificador del empleado
            boolean created = false;
            try {
                WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[contains(.,'Personal Details') or contains(.,'Personal Details')]")
                ));
                created = titulo.isDisplayed();
            } catch (Exception e) {
                // fallback: verificar URL o existencia de un campo personal (p.ej. 'personal' en url)
                try {
                    if (driver.getCurrentUrl().contains("/pim/viewEmployee/") || driver.getCurrentUrl().contains("viewEmployee")) {
                        created = true;
                    } else {
                        // fallback: buscar un label que indique 'Employee Name' o 'Employee Id'
                        created = driver.findElements(By.xpath("//label[contains(.,'Employee Name') or contains(.,'Employee Id')]")).size() > 0;
                    }
                } catch (Exception ignored) {}
            }

            assertTrue("No se detectó creación/visualización de Personal Details", created);

        } catch (Throwable t) {
            // si falla, se guardara una  screenshot para depuración
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File src = ts.getScreenshotAs(OutputType.FILE);
                Path target = Path.of(System.getProperty("user.home"), "crearEmpleado_error.png");
                Files.copy(src.toPath(), target);
                System.out.println("Screenshot guardado en: " + target);
            } catch (Exception e) {
                System.out.println("No se pudo guardar screenshot: " + e.getMessage());
            }
            // volver a lanzar la excepción para que el test falle y veas el stacktrace
            throw new RuntimeException("Error en crearEmpleado: " + t.getMessage(), t);
        }
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
