# Pruebas de Aceptación con ATDD - SmartCampus

Software elegido: **SmartCampus** (frontend `smartcampus-frontend-SIS312` + backend `smartcampus-backend-SIS312`).

Las pruebas siguen los ejemplos de https://github.com/gpalabral/ATDD: **Java + TestNG + Selenium WebDriver + WebDriverManager**, una prueba por archivo, con la Historia de Usuario, el Caso de Prueba, los PASOS y el Resultado Esperado en la cabecera.

| Integrante | Carpeta | Proceso | Pruebas |
|---|---|---|---|
| MARQUEZ ANCASI ALAN IVAN | `MARQUEZ_ANCASI_ALAN_IVAN` | Inicio de sesión | 5 |
| MENCHACA RIVERO LUIS ANDRES | `MENCHACA_RIVERO_LUIS_ANDRES` | Eventos | 5 |
| NOA VARGAS YUDITH | `NOA_VARGAS_YUDITH` | Reclamos | 5 |
| SEVERICH ARAMAYO AXL KEVIN | `SEVERICH_ARAMAYO_AXL_KEVIN` | Noticias | 5 |
| TORREZ CALLE ALVARO ARIEL | `TORREZ_CALLE_ALVARO_ARIEL` | Sugerencias | 5 |
| **Total** | | | **25** |

---

## 1. Procesos / flujos identificados

| N° | Proceso | Pantallas |
|---|---|---|
| 1 | Inicio de sesión del estudiante | Página principal → Iniciar Sesión → Muro de Eventos |
| 2 | Consulta y búsqueda de eventos | Muro de Eventos, Detalle del evento, Calendario |
| 3 | Registro y consulta de reclamos | Reclamos → + Nuevo Reclamo |
| 4 | Consulta y búsqueda de noticias | Página principal, Muro de Noticias, Mis Favoritos |
| 5 | Envío de sugerencias | Sugerencias, Mi Perfil |

## 2. Casos de prueba (tomados del Entregable #2)

| N° | Caso | Proceso | Pasos | Resultado esperado |
|---|---|---|---|---|
| 1 | **TC-001** Verificar que un estudiante con datos correctos puede entrar al sistema y ver su menú | Inicio de sesión | 1. Abrir el portal. 2. Click en INICIAR SESIÓN. 3. Escribir correo y contraseña y click en Ingresar. 4. Revisar el menú lateral. | Se muestra el Muro de Eventos y el menú del estudiante. |
| 2 | **TC-078** Verificar que un estudiante puede filtrar eventos por categoría y buscarlos por nombre | Eventos | 1. Iniciar sesión. 2. Ir a Muro de Eventos. 3. Escribir el nombre de un evento en el buscador. | Solo se muestran los eventos que coinciden. |
| 3 | **TC-109** Verificar que un estudiante puede enviar un reclamo y recibe un número de seguimiento | Reclamos | 1. Iniciar sesión. 2. Ir a Reclamos. 3. Click en + Nuevo Reclamo y llenar el formulario. 4. Enviar. | Se registra el reclamo con su número de seguimiento. |
| 4 | **TC-062** Verificar que un estudiante puede filtrar noticias por categoría y buscarlas por palabra | Noticias | 1. Iniciar sesión. 2. Ir a Muro de Noticias. 3. Escribir una palabra en el buscador. | Solo se muestran las noticias que coinciden. |
| 5 | **TC-101** Verificar que un estudiante puede enviar una sugerencia y verla en su historial | Sugerencias | 1. Iniciar sesión. 2. Ir a Sugerencias. 3. Elegir categoría y escribir el texto. 4. Enviar. | Se muestra "Sugerencia enviada" y aparece en el historial. |

## 3. Pruebas de aceptación (5 por integrante)

| Integrante | Archivo | Caso |
|---|---|---|
| Alan Marquez | `IrAInicioDeSesionTest` | TC-024 |
| | `LoginEstudianteTest` | TC-001 |
| | `MenuDelEstudianteTest` | TC-001 |
| | `LoginCorreoNoRegistradoTest` | TC-004 |
| | `LoginCorreoMalEscritoTest` | TC-005 |
| Luis Menchaca | `VerEventosEnInicioTest` | TC-023 |
| | `VerMuroDeEventosTest` | TC-076 |
| | `BuscarEventoPorNombreTest` | TC-078 |
| | `VerDetalleDeEventoTest` | TC-079 |
| | `AvanzarMesDelCalendarioTest` | TC-095 |
| Yudith Noa | `VerMisReclamosTest` | TC-115 |
| | `AbrirFormularioDeReclamoTest` | TC-109 |
| | `NoEnviarReclamoSinTituloTest` | TC-110 |
| | `EstudianteSinReclamosTest` | TC-115 |
| | `VerTotalDeReclamosTest` | TC-115 |
| Axl Severich | `VerNoticiasEnInicioTest` | TC-023 |
| | `VerMuroDeNoticiasTest` | TC-061 |
| | `BuscarNoticiaPorPalabraTest` | TC-062 |
| | `BuscarNoticiaQueNoExisteTest` | TC-062 |
| | `VerMisFavoritosTest` | TC-064 |
| Alvaro Torrez | `VerFormularioDeSugerenciaTest` | TC-101 |
| | `EnviarSugerenciaTest` | TC-101 |
| | `NoEnviarSugerenciaSinTextoTest` | TC-102 |
| | `VerHistorialDeSugerenciasTest` | TC-103 |
| | `VerMiPerfilTest` | TC-026 |

Cada prueba tiene las 3 partes:

```java
/**************  1. Preparacion de la prueba***********/
//PASO 1. Ingresar a la pagina de SmartCampus  http://localhost:5173/login
//PASO 2. Iniciar sesion con la cuenta de estudiante

/************** 2. Logica de la prueba***************/
//PASO 3. Escribir el nombre de un evento en el buscador

/************ 3. Verificacion de la situacion esperada - Assert ***************/
assertEquals(resultado.getText(), nombreEvento);
```

## 4. Ejecutar las pruebas

Requisitos: Java 8+, Maven, Google Chrome y SmartCampus corriendo en `http://localhost:5173` (`docker compose up -d` en la carpeta `proyect`).

Cuenta de estudiante usada por las pruebas: `estudiante.atdd@ucb.edu.bo` / `Ejemplo123@`.

En Windows basta con ejecutar `ejecutar_pruebas.cmd` (doble clic o desde CMD), que corre las 25 pruebas.

```bash
mvn clean compile test                                              # las 25 pruebas
mvn clean compile test -pl MARQUEZ_ANCASI_ALAN_IVAN                 # las 5 de un integrante
mvn clean compile test -pl MARQUEZ_ANCASI_ALAN_IVAN -Dtest=LoginEstudianteTest   # una sola prueba
```

La guía paso a paso está en `Guia_Pruebas_Aceptacion.pdf`. Para regenerarla: `typst compile guia/guia.typ Guia_Pruebas_Aceptacion.pdf`.
