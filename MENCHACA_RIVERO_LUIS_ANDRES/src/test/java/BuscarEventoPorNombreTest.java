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
//Historia de Usuario: Como estudiante quiero buscar un evento por su nombre
//
//Prueba de Aceptacion / Caso de Prueba   TC-078: Verificar que un estudiante puede filtrar eventos por categoria y buscarlos por nombre
//
//PASO 1. Ingresar a la pagina de inicio de sesion  http://localhost:5173/login
//PASO 2. Iniciar sesion con la cuenta de estudiante
//PASO 3. Escribir el nombre de un evento en el buscador

//Resultado Esperado: El evento buscado se muestra en los resultados
/****************************************/

//Para ejecutar en la linea de comando: mvn clean compile test -Dtest=BuscarEventoPorNombreTest

public class BuscarEventoPorNombreTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception{

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    @Test
    public void buscarEventoPorNombreTest(){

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

        WebElement primerEvento = driver.findElement(By.xpath("//h2[@class=\"event-card__title\"]"));
        String nombreEvento = primerEvento.getText();

        /************** 2. Logica de la prueba***************/

        //PASO 3. Escribir el nombre de un evento en el buscador
        WebElement buscador = driver.findElement(By.xpath("//input[@placeholder=\"Buscar eventos...\"]"));

        buscador.sendKeys(nombreEvento);

        //Esperamos 10 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(10);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        /************ 3. Verificacion de la situacion esperada - Assert ***************/

        WebElement resultado = driver.findElement(By.xpath("//h2[@class=\"event-card__title\"]"));

        assertEquals(resultado.getText(), nombreEvento);

    }

    @AfterTest
    public void closeDriver() throws Exception{
        driver.quit();
    }

}
