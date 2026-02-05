# Project Heimdall: The Valhalla Gateway

![Java Version](https://img.shields.io/badge/Java-17%2B-orange)
![Architecture](https://img.shields.io/badge/Architecture-Hexagonal-blue)
![Build](https://img.shields.io/badge/Build-Maven-red)

##  Contexto de Misión Crítica
En el año 2026. La cantidad de datos generados por dispositivos IoT en ciudades inteligentes ha superado la capacidad de procesamiento de las JVM (Java Virtual Machines) tradicionales debido a la fragmentación de memoria.

Amazon y Microsoft han detectado que sus centros de datos están gastando un 30% de energía extra solo en el "Garbage Collection" de objetos pequeños e inútiles. Han lanzado una iniciativa secreta: Heimdall. Tu misión es construir el motor de procesamiento que filtrará y normalizará estos datos antes de que lleguen a la nube. Si tu software falla o es lento, la red eléctrica de una ciudad entera podría desestabilizarse por latencia.


---

##  Arquitectura de Software: Hexagonal (Ports & Adapters)

Para este proyecto utilizaremos la **Arquitectura Hexagonal**, la más robusta para sistemas escalables. Esta separa el dominio de la infraestructura, permitiendo pruebas unitarias puras y alta mantenibilidad.

Esta arquitectura es la favorita de empresas como **Netflix, Amazon y Google** porque permite que el "corazón" de tu aplicación (la lógica de negocio) esté totalmente aislado de herramientas externas como bases de datos, APIs o incluso el sistema de logs. Si mañana decides cambiar Log4j por otra herramienta, tu lógica de negocio no cambia ni un ápice.


### Estructura de Paquetes (Enterprise Standard)
```text
Project-Heimdall/
│
├── pom.xml                        # Configuración de dependencias (Log4j2, JUnit 5, Lombok)
├── README.md                      # Documentación del proyecto
│
├── src/
│   ├── main/
│   │   ├── java/com/heimdall/
│   │   │   ├── domain/            # Capa de Dominio (Lógica Pura)
│   │   │   │   ├── model/
│   │   │   │   │   ├── TelemetryData.java       (Interface)
│   │   │   │   │   ├── ThermalRecord.java       (Record)
│   │   │   │   │   └── PowerRecord.java         (Record)
│   │   │   │   ├── ports/
│   │   │   │   │   ├── IngressPort.java         (Interface)
│   │   │   │   │   └── ProcessingPort.java      (Interface)
│   │   │   │   └── service/
│   │   │   │       └── TelemetryProcessor.java  (Service/UseCase)
│   │   │   │
│   │   │   ├── application/       # Adaptadores de Entrada (Drivers)
│   │   │   │   ├── factory/
│   │   │   │   │   └── SensorFactory.java       (Factory Pattern)
│   │   │   │   └── controller/
│   │   │   │       └── TelemetryCLI.java        (Simulador de consola)
│   │   │   │
│   │   │   └── infrastructure/    # Adaptadores de Salida (Driven)
│   │   │       ├── config/
│   │   │       │   └── SystemConfig.java        (Singleton Pattern)
│   │   │       ├── exceptions/
│   │   │       │   ├── HeimdallBaseException.java
│   │   │       │   └── DataCorruptionException.java
│   │   │       └── strategy/
│   │   │           ├── FilteringStrategy.java   (Interface)
│   │   │           ├── AggressiveFilter.java    (Strategy Implementation)
│   │   │           └── BasicFilter.java         (Strategy Implementation)
│   │   │
│   │   └── resources/             # Archivos de configuración
│   │       ├── log4j2.xml         # Configuración profesional de Logs
│   │       └── application.properties
│   │
│   └── test/                      # Pruebas Unitarias y de Integración
│       └── java/com/heimdall/
│           ├── domain/
│           │   └── TelemetryProcessorTest.java
│           ├── application/
│           │   └── SensorFactoryTest.java
│           └── infrastructure/
│               └── FilteringStrategyTest.java
```
