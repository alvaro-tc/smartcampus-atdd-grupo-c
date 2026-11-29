#let datos = json("pruebas.json")
#let azul = rgb("#1f4e79")

#set document(title: "Guía para ejecutar las pruebas de aceptación - SmartCampus")
#set page(paper: "a4", margin: (x: 2cm, y: 2cm), numbering: "1")
#set text(lang: "es", size: 10pt)
#set heading(numbering: "1.")
#show heading.where(level: 1): it => block(above: 1.2em, below: 0.8em, text(fill: azul, size: 14pt, it))
#show raw.where(block: true): it => block(fill: luma(240), inset: 8pt, radius: 4pt, width: 100%, it)

#align(center)[
  #text(size: 20pt, weight: "bold", fill: azul)[Guía para ejecutar las pruebas de aceptación]
  #v(0.2em)
  #text(size: 12pt)[SmartCampus — ATDD con Java, TestNG y Selenium]
  #v(0.2em)
  #text(size: 10pt, fill: luma(90))[25 pruebas de aceptación · 5 por integrante · 1 prueba por archivo]
]

#v(1em)

= Requisitos

- *Java 8* o superior y *Maven 3.6+*. Comprobar con:

```bash
java -version
mvn -version
```

- *Google Chrome* instalado. No hace falta descargar el `chromedriver`: *WebDriverManager* lo descarga solo la primera vez (se necesita internet).
- *SmartCampus corriendo* en `http://localhost:5173`. Desde la carpeta `proyect`:

```bash
docker compose up -d
```

- Cuenta de estudiante que usan las pruebas:

#table(
  columns: (auto, 1fr),
  inset: 6pt,
  stroke: 0.5pt + luma(180),
  [*Correo*], [`estudiante.atdd@ucb.edu.bo`],
  [*Contraseña*], [`Ejemplo123@`],
)

= Comandos

Abrir una terminal en la carpeta `ENTREGABLE #6 Pruebas de aceptacion` (donde está el `pom.xml` principal).

#table(
  columns: (auto, 1fr),
  inset: 6pt,
  stroke: 0.5pt + luma(180),
  fill: (_, y) => if y == 0 { azul.lighten(80%) },
  [*Qué se quiere probar*], [*Comando*],
  [Las 25 pruebas], [`mvn clean compile test`],
  [Las 5 pruebas de un integrante], [`mvn clean compile test -pl CARPETA`],
  [Una sola prueba], [`mvn clean compile test -pl CARPETA -Dtest=ArchivoTest`],
)

Ejemplo para una sola prueba:

```bash
mvn clean compile test -pl MARQUEZ_ANCASI_ALAN_IVAN -Dtest=LoginEstudianteTest
```

Al ejecutar se abre Chrome, se ven los pasos de la prueba (abrir la página, escribir, hacer click) y al final se cierra solo.

Resultado esperado:

```
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

- `Failures` > 0: un `assert` no se cumplió o no se encontró un elemento en la página.
- Cada `findElement` espera hasta 30 segundos a que aparezca el elemento (`implicitlyWait`), porque el backend usa una base de datos remota y algunas pantallas tardan en cargar. Si aun así falla por tiempo, volver a ejecutar la prueba.

= Desde el IDE

- *IntelliJ IDEA*: `File → Open` → seleccionar el `pom.xml` principal → abrir como proyecto. Abrir cualquier archivo `...Test.java` y pulsar el ▶ verde junto a la clase.
- *VS Code*: instalar _Extension Pack for Java_ y _Test Runner for Java_, abrir la carpeta y usar el ▶ (_Run Test_) sobre la clase.
- *Eclipse*: instalar el plugin de TestNG, `File → Import → Existing Maven Projects`, clic derecho en el archivo → `Run As → TestNG Test`.

= Procesos y casos de prueba (Entregable #2)

#table(
  columns: (auto, auto, 1fr),
  inset: 5pt,
  stroke: 0.5pt + luma(180),
  fill: (_, y) => if y == 0 { azul.lighten(80%) },
  [*Proceso*], [*Caso*], [*Descripción*],
  [Inicio de sesión], [TC-001], [Verificar que un estudiante con datos correctos puede entrar al sistema y ver su menú],
  [Eventos], [TC-078], [Verificar que un estudiante puede filtrar eventos por categoría y buscarlos por nombre],
  [Reclamos], [TC-109], [Verificar que un estudiante puede enviar un reclamo y recibe un número de seguimiento],
  [Noticias], [TC-062], [Verificar que un estudiante puede filtrar noticias por categoría y buscarlas por palabra],
  [Sugerencias], [TC-101], [Verificar que un estudiante puede enviar una sugerencia y verla en su historial],
)

= Estructura de cada prueba

Cada archivo tiene una sola prueba con sus 3 partes:

```java
@Test
public void buscarEventoPorNombreTest(){

    /**************  1. Preparacion de la prueba***********/
    //PASO 1. Ingresar a la pagina de SmartCampus  http://localhost:5173/login
    //PASO 2. Iniciar sesion con la cuenta de estudiante

    /************** 2. Logica de la prueba***************/
    //PASO 3. Escribir el nombre de un evento en el buscador
    buscador.sendKeys(nombreEvento);

    /************ 3. Verificacion de la situacion esperada - Assert ***************/
    assertEquals(resultado.getText(), nombreEvento);
}
```

Las pruebas están en `CARPETA/src/test/java/`.

#for p in datos [
  #pagebreak()
  = #p.nombre

  #table(
    columns: (auto, 1fr),
    inset: 5pt,
    stroke: none,
    [*Proceso de SmartCampus:*], p.modulo,
    [*Carpeta:*], raw(p.carpeta),
    [*Todas sus pruebas:*], raw("mvn clean compile test -pl " + p.carpeta),
    [*Una prueba:*], raw("mvn clean compile test -pl " + p.carpeta + " -Dtest=<Archivo>"),
  )

  #table(
    columns: (auto, auto, auto, 1fr),
    inset: 5pt,
    stroke: 0.5pt + luma(180),
    fill: (_, y) => if y == 0 { azul.lighten(80%) } else if calc.even(y) { luma(247) },
    [*N°*], [*Archivo (`-Dtest=`)*], [*Caso*], [*Resultado esperado*],
    ..p.pruebas.enumerate().map(((i, t)) => (str(i + 1), text(size: 8pt, raw(t.archivo)), t.tc, text(size: 9pt, t.req))).flatten()
  )
]
