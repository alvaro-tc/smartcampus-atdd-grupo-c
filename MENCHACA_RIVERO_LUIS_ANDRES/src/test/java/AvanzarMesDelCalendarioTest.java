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
//Historia de Usuario: Como estudiante quiero moverme entre los meses de mi calendario
//
//Prueba de Aceptacion / Caso de Prueba   TC-095: Verificar que es posible avanzar y retroceder entre meses del calendario
//
//PASO 1. Ingresar a la pagina de inicio de sesion  http://localhost:5173/login
//PASO 2. Iniciar sesion con la cuenta de estudiante
//PASO 3. Hacer click en el menu Calendario
//PASO 4. Hacer click en el boton Siguiente mes

//Resultado Esperado: El calendario muestra un mes diferente
/****************************************/

//Para ejecutar en la linea de comando: mvn clean compile test -Dtest=AvanzarMesDelCalendarioTest

public class AvanzarMesDelCalendarioTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception{

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    @Test
    public void avanzarMesDelCalendarioTest(){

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

        //PASO 3. Hacer click en el menu Calendario
        WebElement menu = driver.findElement(By.xpath("//a[@href=\"/estudiante/calendario\"]"));
        menu.click();

        //Esperamos 15 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(15);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        WebElement mes = driver.findElement(By.xpath("//div[@class=\"month-year\"]"));
        String mesActual = mes.getText();

        /************** 2. Logica de la prueba***************/

        //PASO 4. Hacer click en el boton Siguiente mes
        WebElement botonSiguiente = driver.findElement(By.xpath("//button[@title=\"Siguiente mes\"]"));
        botonSiguiente.click();

        //Esperamos 10 segundos para que se renderice la pagina
        try{
            TimeUnit.SECONDS.sleep(10);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        String mesSiguiente = driver.findElement(By.xpath("//div[@class=\"month-year\"]")).getText();

        System.out.println("Mes actual: "+mesActual+" - Mes siguiente: "+mesSiguiente);

        /************ 3. Verificacion de la situacion esperada - Assert ***************/

        boolean cambioDeMes = !mesActual.equals(mesSiguiente);
        assertEquals(cambioDeMes, true);

    }

    @AfterTest
    public void closeDriver() throws Exception{
        driver.quit();
    }

}
