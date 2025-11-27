# Sistema de Gestión de Contenido Audiovisual (Refactorización MVC)

Este proyecto consiste en la refactorización integral de un sistema legado de gestión de contenidos audiovisuales. El objetivo principal fue migrar de una arquitectura monolítica a una
arquitectura **MVC (Modelo-Vista-Controlador)**, aplicando rigurosamente principios de **Código Limpio (Clean Code)** y **SOLID** para mejorar la mantenibilidad y escalabilidad del software.

# 📋 Cambios Realizados y Mejoras

A diferencia de la versión anterior, esta implementación introduce mejoras significativas en la arquitectura y funcionalidad:

* **Arquitectura MVC:** Se separó la lógica de negocio (`controlador`), la representación de datos (`modelo`) y la interacción con el usuario (`vista`).
* **Persistencia de Datos:** Se eliminaron los datos "quemados" (hardcoded). Ahora el sistema carga dinámicamente la información desde 5 archivos CSV distintos.
* **Extensibilidad (OCP):** Se agregaron nuevos formatos de contenido (**Comerciales** y **Videos de TikTok**) extendiendo la clase base sin modificar la lógica existente.
* **Clean Code:** Se eliminaron métodos de impresión en consola dentro de las entidades (violación de SRP), reemplazándolos por métodos `toString()` formateados.

# 🛠️ Estructura del Código

El código fuente se encuentra organizado en los siguientes paquetes bajo la carpeta `src`:

* **`modelo`**: Contiene las entidades del negocio (`Pelicula`, `SerieDeTV`, `Documental`, `Comercial`, `VideoTikTok`) y clases auxiliares (`Actor`, `Temporada`, `Investigador`).
* **`vista`**: Contiene la clase `VentanaConsola`, responsable de mostrar los menús y listados al usuario.
* **`controlador`**: Contiene la clase `Controlador`, que coordina la comunicación entre el Modelo y la Vista.
* **`datos`**: Contiene la clase `CargaDatos`, encargada de leer y parsear los archivos CSV.
* **`Main`**: Punto de entrada principal de la aplicación.

# 🚀 Instrucciones de Instalación y Ejecución

# Prerrequisitos
* Java JDK 8 o superior.
* Eclipse IDE (recomendado) o cualquier otro IDE compatible.
* Librería **JUnit 4** (para ejecutar las pruebas).

# Pasos para Ejecutar
1.  **Clonar el repositorio:**
    ```bash
    git clone [https://github.com/learsilevin-debug/Tarea_U4_POOMN.git]
    ```
2.  **Importar en Eclipse:**
    * Vaya a `File` > `Open Projects from File System...`
    * Seleccione la carpeta del proyecto descargado.
3.  **Verificar Archivos CSV:**
    * Asegúrese de que los archivos `peliculas.csv`, `series.csv`, `documentales.csv`, `comerciales.csv` y `tiktoks.csv` se encuentren en
       la **raíz del proyecto** (al mismo nivel que la carpeta `src`, **no** dentro de ella).
4.  **Ejecutar la Aplicación:**
    * Abra el archivo `src/Main/Main.java`.
    * Haga clic derecho > `Run As` > `Java Application`.

# 🧪 Ejecución de Pruebas Unitarias

El proyecto incluye una suite de pruebas automatizadas para verificar la integridad de la lógica y la lectura de datos.

* **Ubicación:** Carpeta `PruebasUnitarias` (paquete `pruebas`).
* **Framework:** JUnit 4.

# Cómo correr las pruebas:
1.  En el explorador de proyectos, navegue a la carpeta `PruebasUnitarias`.
2.  Haga clic derecho sobre el paquete `pruebas` (o sobre un archivo individual como `PeliculaTest.java`).
3.  Seleccione **`Run As`** > **`JUnit Test`**.
4.  Verifique que la barra de resultados de JUnit se muestre en **VERDE** (0 Errors, 0 Failures).


## ✒️ Autor
* **[MICHAEL NIVELO]**
* Universidad Politécnica Salesiana
* Asignatura: Programación Orientada a Objetos
