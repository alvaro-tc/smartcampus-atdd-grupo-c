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
//Historia de Usuario: Como estudiante quiero entrar al sistema con mi correo y contrasena
//
//Prueba de Aceptacion / Caso de Prueba   TC-001: Verificar que un estudiante con datos correctos puede entrar al sistema y ver su menu
//
//PASO 1. Ingresar a la pagina de inicio de sesion  http://localhost:5173/login
//PASO 2. Escribir el correo y la contrasena del estudiante y hacer click en Ingresar

//Resultado Esperado: Se entra al sistema y se muestra la pantalla Muro de Eventos
/****************************************/

//Para ejecutar en la linea de comando: mvn clean compile test -Dtest=LoginEstudianteTest

public class LoginEstudianteTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception{

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    @Test
    public void loginEstudianteTest(){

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

        //PASO 2. Escribir el correo y la contrasena del estudiante y hacer click en Ingresar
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

        /************ 3. Verificacion de la situacion esperada - Assert ***************/

        WebElement tituloPagina = driver.findElement(By.xpath("//h1[@class=\"page-title\"]"));

        assertEquals(tituloPagina.getText(), "Muro de Eventos");

    }

    @AfterTest
    public void closeDriver() throws Exception{
        driver.quit();
    }

}
