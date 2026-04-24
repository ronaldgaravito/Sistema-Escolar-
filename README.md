#  Sistema de Gestión Académica (Spring Boot + Oracle)

Este es un sistema integral de administración académica desarrollado como proyecto final de Bases de Datos. Su objetivo principal es gestionar estudiantes, asignaturas, programas académicos, pensums y el historial de notas, delegando la lógica de negocio compleja y la integridad de los datos directamente al motor de base de datos.

##  Características Principales

*   **Arquitectura Robusta:** El backend en Java (Spring Boot) actúa como intermediario, mientras que **Oracle Database** maneja la lógica central mediante Procedimientos Almacenados, Vistas, Funciones y Triggers.
*   **Seguridad Basada en Roles:** Implementación de `Spring Security` con contraseñas encriptadas en `BCrypt`.
    *    **ADMIN:** Acceso total a creación, edición y eliminación de registros, así como asignación de pensums.
    *    **STUDENT:** Acceso restringido en modo "solo lectura" para consultar historial y promedios.
*   **Interfaz Moderna (UI/UX):** Diseño frontend construido con `Thymeleaf` y `Bootstrap 5`, empleando un estilo *Glassmorphism* (efecto cristal) elegante, limpio e intuitivo.
*   **Buscador Universal:** Script de filtrado en tiempo real integrado en todas las tablas del sistema para una búsqueda ágil de estudiantes o asignaturas.
*   **Importación Masiva:** Capacidad para cargar programas académicos directamente desde un archivo `.csv`.

##  Lógica en Base de Datos (Oracle)

El mayor valor técnico de este proyecto reside en el aprovechamiento de características avanzadas de Oracle:

*   **Procedimientos Almacenados (SP):**
    *   `SP_ING_TERC_PENSUMS`: Asigna un estudiante a un pensum y calcula automáticamente el periodo académico actual basado en `SYSDATE`.
    *   `SP_ING_ASIGNATURAS`: Gestiona la inserción segura de nuevas asignaturas.
*   **Funciones y Vistas:**
    *   `SP_PROMEDIO`: Función en BD que calcula dinámicamente el promedio ponderado (nota * créditos) de un estudiante en tiempo real.
    *   `V_AUDITORIAS`: Vista compleja que utiliza la función `LISTAGG` para concatenar y formatear las notas y asignaturas de cada alumno.
*   **Triggers (Disparadores):**
    *   `TR_AUDITA_NOTAS`: Un vigilante silencioso que se dispara en cada `UPDATE` de una nota. Captura el usuario de BD, fecha, nota anterior y nueva, almacenándolo en una tabla de auditoría para seguridad.

##  Tecnologías Utilizadas

*   **Backend:** Java 21, Spring Boot, Spring MVC, Spring Security, Spring Data JDBC (JdbcTemplate).
*   **Base de Datos:** Oracle Database (Express Edition).
*   **Frontend:** HTML5, CSS3, Bootstrap 5, Thymeleaf, JavaScript Vanilla, FontAwesome.
*   **Herramientas:** Maven, Git.

##  Instalación y Uso Local

1.  **Clonar el repositorio:**
    ```bash
    git clone https://github.com/ronaldgaravito/Sistema-Escolar-.git
    ```
2.  **Configurar Base de Datos:**
    *   Tener instalado Oracle Database.
    *   Ejecutar los scripts SQL (si se proporcionan) para crear las tablas, SPs y Triggers.
    *   Actualizar el archivo `application.properties` con tus credenciales de Oracle (`spring.datasource.username` y `spring.datasource.password`).
3.  **Ejecutar la aplicación:**
    *   Abre el proyecto en tu IDE favorito (IntelliJ, VS Code, Eclipse).
    *   Ejecuta la clase principal `Application.java` o usa Maven:
    ```bash
    mvn spring-boot:run
    ```

---
*Desarrollado por Ronald Garavito.*