package cl.kibernummactividad4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class FormularioTest {
    WebDriver driver;

    @BeforeEach
    void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    void validarFormulario(){
        driver.get("https://demoqa.com/automation-practice-form");
        WebElement campoFirstName = driver.findElement(By.id("firstName"));
        WebElement campoLastName = driver.findElement(By.id("lastName"));
        WebElement campoEmail = driver.findElement(By.id("userEmail"));
        WebElement etiquetaFemenino = driver.findElement(By.xpath("//label[@for='gender-radio-2']"));
        WebElement campoMobile = driver.findElement(By.id("userNumber"));
        WebElement campoFecha = driver.findElement(By.id("dateOfBirthInput"));
        WebElement campoSubjects = driver.findElement(By.id("subjectsInput"));
        WebElement etiquetaHobbieReading = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-2']"));
        WebElement etiquetaHobbieMusic = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-3']"));
        WebElement campoAddress = driver.findElement(By.id("currentAddress"));
        WebElement campoState = driver.findElement(By.id("react-select-3-input"));
        WebElement campoCity = driver.findElement(By.id("react-select-4-input"));
        //WebElement submit = driver.findElement(By.id("submit"));

        // Campos nombre, apellido y correo.
        campoFirstName.sendKeys("Laura");
        campoLastName.sendKeys("Rodríguez");
        campoEmail.sendKeys("laura@test.com");

        // Se marca radio button para seleccionar "Femenino".
        etiquetaFemenino.click();

        // Campo Mobile
        campoMobile.sendKeys("987654321");

        //Se realiza scroll para visualizar campo fecha, ya que con publicidad,
        //este punto no se logra ver.
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", campoFecha);
        campoFecha.click(); //Clic para visualizar la interfaz de la fecha
        campoFecha.sendKeys(Keys.CONTROL + "a"); //CTRL+a para seleccionar todo el texto
        campoFecha.sendKeys("24-07-2025"); //Al estar todo seleccionado, se reemplazará la fecha.
        campoFecha.sendKeys(Keys.ENTER);

        //Campo Subject
        campoSubjects.sendKeys("Com");
        campoSubjects.sendKeys(Keys.ENTER);

        //Selección de Hobbies
        etiquetaHobbieReading.click();
        etiquetaHobbieMusic.click();

        //Se agrega dirección
        campoAddress.sendKeys("Castillo de Hogwarts, Tierras Altas de Escocia, Reino Unido.");

        //Seleccionar en desplegables estado NCR y ciudad Delhi.
        campoState.sendKeys("NCR");
        campoState.sendKeys(Keys.ENTER);
        campoCity.sendKeys("Delhi");
        campoCity.sendKeys(Keys.ENTER);

        // Validación de tres campos.
        assertEquals("Laura", campoFirstName.getAttribute("value"));
        assertEquals("Rodríguez", campoLastName.getAttribute("value"));
        assertEquals("laura@test.com", campoEmail.getAttribute("value"));
    }
 
   
    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}
