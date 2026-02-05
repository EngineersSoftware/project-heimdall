# 🌩️ Project Heimdall: The Valhalla Gateway

![Java Version](https://img.shields.io/badge/Java-17%2B-orange)
![Architecture](https://img.shields.io/badge/Architecture-Hexagonal-blue)
![Build](https://img.shields.io/badge/Build-Maven-red)
![SOLID](https://img.shields.io/badge/Principles-SOLID-green)

## 📜 Contexto de Misión Crítica
En 2026, ante la saturación de datos en la nube, el consorcio de Big Tech (Google, Amazon, Oracle) ha lanzado la iniciativa **Project Heimdall**. Este sistema es un gateway de telemetría de ultra-rendimiento diseñado para filtrar y normalizar datos IoT antes de que impacten los clústeres de computación. 

El proyecto implementa las bases de lo que será **Project Valhalla**, priorizando la **inmutabilidad** y la **eficiencia de memoria**.

---

## 🏛️ Arquitectura de Software: Hexagonal (Puertos y Adaptadores)

Heimdall utiliza una Arquitectura Hexagonal para garantizar que el dominio (la lógica de negocio) permanezca puro y agnóstico a las herramientas externas (Logs, Bases de Datos, APIs).



### Estructura del Proyecto
* **`domain`**: Contiene la lógica pura.
    * `model`: Uso de **Java Records** para inmutabilidad estilo Valhalla.
    * `ports`: Interfaces que definen los contratos de entrada (`IngressPort`) y salida.
    * `service`: El orquestador (`TelemetryProcessor`) que implementa los casos de uso.
* **`application`**: Adaptadores primarios (Drivers).
    * `factory`: Implementación del **Patrón Factory** para la creación de sensores.
    * `controller`: CLI que simula el flujo de datos.
* **`infrastructure`**: Adaptadores secundarios (Driven).
    * `strategy`: Implementación del **Patrón Strategy** para algoritmos de filtrado dinámicos.
    * `logging`: Configuración de trazabilidad con **SLF4J + Log4j2**.

---

## 🛠️ Tecnologías y Patrones Aplicados
* **Inversión de Dependencias (DIP):** El controlador se comunica con el dominio solo a través de interfaces (`IngressPort`).
* **Estrategias de Filtrado:** Permite cambiar el rigor de la validación en caliente sin modificar el procesador.
* **Logs Multi-Destino:** Configuración profesional de Log4j2 para salida simultánea a Consola (INFO) y Archivo (DEBUG/ERROR) con rotación automática.
* **Pruebas Unitarias:** Cobertura de lógica de negocio y casos de borde con JUnit 5.

---

## 🚀 Cómo Ejecutar

### 1. Requisitos
* Java 17 o superior.
* Maven 3.6+.

### 2. Instalación y Test
```bash
mvn clean compile
mvn test