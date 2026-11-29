import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.testng.Assert.assertEquals;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

/****************************************/
//Historia de Usuario: Como estudiante quiero enviar una sugerencia para mejorar la universidad
//
//Prueba de Aceptacion / Caso de Prueba   TC-101: Verificar que un estudiante puede enviar una sugerencia y verla en su historial
//
//PASO 1. Ingresar a la pagina de inicio de sesion  http://localhost:5173/login
//PASO 2. Iniciar sesion con la cuenta de estudiante
//PASO 3. Hacer click en el menu Sugerencias
//PASO 4. Elegir la categoria, escribir la sugerencia y hacer click en Enviar

//Resultado Esperado: Se muestra la ventana Sugerencia enviada
/****************************************/

//Para ejecutar en la linea de comando: mvn clean compile test -Dtest=EnviarSugerenciaTest

public class EnviarSugerenciaTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception{

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    @Test
    public void enviarSugerenciaTest(){

        /**************  1. Preparacion de la prueba***********/

        //PASO 1. Ingresar a la pagina de SmartCampus  http://localhost:5173/login
        String smartCampusUrl = "http://localhost:5173/login";
        driver.get(smartCampusUrl);

        //Esperamos 3 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(3);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        //PASO 2. Iniciar sesion con la cuenta de estudiante
        WebElement correo = driver.findElement(By.xpath("//*[@id=\"email\"]"));
        correo.sendKeys("estudiante.atdd@ucb.edu.bo");

        WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
        password.sendKeys("Ejemplo123@");

        WebElement botonIngresar = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
        botonIngresar.click();

        //Esperamos 10 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(10);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        //PASO 3. Hacer click en el menu Sugerencias
        WebElement menu = driver.findElement(By.xpath("//a[@href=\"/estudiante/sugerencias\"]"));
        menu.click();

        //Esperamos 15 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(15);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************** 2. Logica de la prueba***************/

        //PASO 4. Elegir la categoria, escribir la sugerencia y hacer click en Enviar
        WebElement categoria = driver.findElement(By.xpath("//option[@value=\"CLASES\"]"));
        categoria.click();

        WebElement texto = driver.findElement(By.xpath("//textarea"));
        texto.sendKeys("Grabar las clases virtuales para poder repasarlas");

        WebElement botonEnviar = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
        botonEnviar.click();

        //Esperamos 15 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(15);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************ 3. Verificacion de la situacion esperada - Assert ***************/

        WebElement ventana = driver.findElement(By.xpath("//h3[contains(text(),\"Sugerencia enviada\")]"));

        assertEquals(ventana.isDisplayed(), true);

    }

    @AfterTest
    public void closeDriver() throws Exception{
        driver.quit();
    }

}
