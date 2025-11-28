===============          Examen Automatización           ===============

Proyecto de Automatización de Pruebas con Java, Maven, JUnit y Selenium




===============          Descripción del Proyecto        ===============

Este repositorio contiene el desarrollo del Examen de Automatización,donde se implementan pruebas automatizadas
utilizando:
Java + Selenium WebDriver + JUnit 5 
Y siguiendo buenas prácticas, estructura modular y uso del patrón Page Object Model (POM).

Las pruebas fueron diseñadas para validar flujos críticos dentro de la aplicación bajo prueba, garantizando estabilidad, mantenibilidad y escalabilidad del código.

Las Tecnologías Utilizadas
Tecnología	              Versión	                  Descripción
Java	                    17+	                      Lenguaje principal del proyecto
Maven	                    3.x	                      Gestión de dependencias y build
Selenium WebDriver	      Última estable	          Automatización de navegadores
JUnit 5	                  5.x	                      Framework para pruebas
WebDriverManager	        Última estable	          Gestión automática de drivers
Git / GitHub	            –	                        Control de versiones
========================================================================



===============          La Estructura del Proyecto         ===============
examen-automatizacion/
│── src/
│   ├── main/java/...     # Código base si aplica
│   └── test/java/
│       ├── pages/        # Page Objects
│       ├── tests/        # Casos de prueba
│       └── utils/        # Utilidades comunes
│
│── pom.xml               # Dependencias Maven
│── README.md             # Documentación del proyecto
========================================================================


===============          EJECUCION DE PRUEBAS             ===============
  * Comando para validar que todo funciona:
      mvn clean test

  * Ejecutar un test específico:
      mvn -Dtest=NombreDelTest test
========================================================================



===============          EVIDENCIAS                   ===============
El proyecto incluye:

- Capturas automáticas ante fallos 
- Logs de ejecución
- Reportes generados por Maven Surefire (target/surefire-reports)
========================================================================


===============          CONFIGURACION REQUERIDA     ===============
Antes de ejecutar, asegúrate de tener instalado:

-  Java 17+
-  Maven 3.8+
-  Google Chrome / Edge / Firefox (según tu configuración)
-  Git configurado con tus credenciales

WebDriverManager se encarga automáticamente de los drivers.
========================================================================


===============          AUTOR        ===============
Ignacio Dinamarca
Examen Automatización – 2025
Repositorio GitHub: https://github.com/IgnacioDnmk/Examen-automatizacion1.0
========================================================================
