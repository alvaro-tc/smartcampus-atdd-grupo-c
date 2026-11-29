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
//Historia de Usuario: Como visitante quiero llegar a la pantalla para entrar al sistema desde la pagina principal
//
//Prueba de Aceptacion / Caso de Prueba   TC-024: Verificar que desde la pagina principal es posible llegar a la pantalla para entrar al sistema
//
//PASO 1. Ingresar a la pagina de SmartCampus  http://localhost:5173/
//PASO 2. Hacer click en el boton INICIAR SESION

//Resultado Esperado: Se muestra la pantalla con el titulo Iniciar Sesion
/****************************************/

//Para ejecutar en la linea de comando: mvn clean compile test -Dtest=IrAInicioDeSesionTest

public class IrAInicioDeSesionTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception{

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    @Test
    public void irAInicioDeSesionTest(){

        /**************  1. Preparacion de la prueba***********/

        //PASO 1. Ingresar a la pagina de SmartCampus  http://localhost:5173/
        String smartCampusUrl = "http://localhost:5173/";
        driver.get(smartCampusUrl);

        //Esperamos 3 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(3);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************** 2. Logica de la prueba***************/

        //PASO 2. Hacer click en el boton INICIAR SESION
        WebElement botonLogin = driver.findElement(By.xpath("//button[@class=\"btn-login\"]"));

        System.out.println("Se muestra el texto del boton: "+botonLogin.getText());

        botonLogin.click();

        //Esperamos 3 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(3);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************ 3. Verificacion de la situacion esperada - Assert ***************/

        WebElement titulo = driver.findElement(By.xpath("//div[@class=\"form-heading\"]/h1"));

        assertEquals(titulo.getText(), "Iniciar Sesión");

    }

    @AfterTest
    public void closeDriver() throws Exception{
        driver.quit();
    }

}
