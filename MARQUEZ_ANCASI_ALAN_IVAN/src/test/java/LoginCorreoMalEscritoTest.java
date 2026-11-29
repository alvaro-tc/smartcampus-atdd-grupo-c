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
//Historia de Usuario: Como estudiante quiero que el sistema me avise si escribi mal mi correo
//
//Prueba de Aceptacion / Caso de Prueba   TC-005: Verificar que el sistema no permite intentar entrar con un correo mal escrito
//
//PASO 1. Ingresar a la pagina de inicio de sesion  http://localhost:5173/login
//PASO 2. Escribir el correo usuario@ucb y una contrasena y hacer click en Ingresar

//Resultado Esperado: Se muestra el mensaje Formato de correo invalido
/****************************************/

//Para ejecutar en la linea de comando: mvn clean compile test -Dtest=LoginCorreoMalEscritoTest

public class LoginCorreoMalEscritoTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception{

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    @Test
    public void loginCorreoMalEscritoTest(){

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

        /************** 2. Logica de la prueba***************/

        //PASO 2. Escribir el correo usuario@ucb y una contrasena y hacer click en Ingresar
        WebElement correo = driver.findElement(By.xpath("//*[@id=\"email\"]"));
        correo.sendKeys("usuario@ucb");

        WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
        password.sendKeys("Prueba1234");

        WebElement botonIngresar = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
        botonIngresar.click();

        //Esperamos 10 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(10);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************ 3. Verificacion de la situacion esperada - Assert ***************/

        WebElement mensajeError = driver.findElement(By.xpath("//span[@class=\"err-msg\"]"));

        assertEquals(mensajeError.getText(), "Formato de correo inválido");

    }

    @AfterTest
    public void closeDriver() throws Exception{
        driver.quit();
    }

}
