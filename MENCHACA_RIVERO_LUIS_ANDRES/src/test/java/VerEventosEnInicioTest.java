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
//Historia de Usuario: Como visitante quiero ver los eventos de la UCB sin entrar al sistema
//
//Prueba de Aceptacion / Caso de Prueba   TC-023: Verificar que la pagina principal muestra eventos sin necesidad de entrar al sistema
//
//PASO 1. Ingresar a la pagina de SmartCampus  http://localhost:5173/
//PASO 2. Hacer click en EVENTOS en el menu superior

//Resultado Esperado: Se muestra la seccion Eventos en la UCB
/****************************************/

//Para ejecutar en la linea de comando: mvn clean compile test -Dtest=VerEventosEnInicioTest

public class VerEventosEnInicioTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception{

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    @Test
    public void verEventosEnInicioTest(){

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

        //PASO 2. Hacer click en EVENTOS en el menu superior
        WebElement linkEventos = driver.findElement(By.xpath("//a[@href=\"#eventos\"]"));
        linkEventos.click();

        //Esperamos 3 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(3);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************ 3. Verificacion de la situacion esperada - Assert ***************/

        WebElement tituloSeccion = driver.findElement(By.xpath("//*[@id=\"eventos\"]//h2"));

        assertEquals(tituloSeccion.getText(), "Eventos en la UCB");

    }

    @AfterTest
    public void closeDriver() throws Exception{
        driver.quit();
    }

}
