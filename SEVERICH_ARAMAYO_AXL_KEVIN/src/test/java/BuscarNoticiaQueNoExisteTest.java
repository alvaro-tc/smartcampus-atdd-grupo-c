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
//Historia de Usuario: Como estudiante quiero que el sistema me avise si no encuentra la noticia que busco
//
//Prueba de Aceptacion / Caso de Prueba   TC-062: Verificar que un estudiante puede filtrar noticias por categoria y buscarlas por palabra
//
//PASO 1. Ingresar a la pagina de inicio de sesion  http://localhost:5173/login
//PASO 2. Iniciar sesion con la cuenta de estudiante
//PASO 3. Hacer click en el menu Muro de Noticias
//PASO 4. Escribir una palabra que no existe en el buscador

//Resultado Esperado: Se muestra el mensaje Sin resultados
/****************************************/

//Para ejecutar en la linea de comando: mvn clean compile test -Dtest=BuscarNoticiaQueNoExisteTest

public class BuscarNoticiaQueNoExisteTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception{

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    @Test
    public void buscarNoticiaQueNoExisteTest(){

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

        //PASO 3. Hacer click en el menu Muro de Noticias
        WebElement menu = driver.findElement(By.xpath("//a[@href=\"/estudiante/noticias\"]"));
        menu.click();

        //Esperamos 15 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(15);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************** 2. Logica de la prueba***************/

        //PASO 4. Escribir una palabra que no existe en el buscador
        WebElement buscador = driver.findElement(By.xpath("//input[@placeholder=\"Buscar noticias...\"]"));

        buscador.sendKeys("zzzxxxyyy");

        //Esperamos 10 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(10);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************ 3. Verificacion de la situacion esperada - Assert ***************/

        WebElement mensaje = driver.findElement(By.xpath("//h3[contains(text(),\"Sin resultados\")]"));

        assertEquals(mensaje.isDisplayed(), true);

    }

    @AfterTest
    public void closeDriver() throws Exception{
        driver.quit();
    }

}
