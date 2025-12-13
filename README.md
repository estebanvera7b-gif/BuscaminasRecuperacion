# 💣 Buscaminas - Examen de Recuperación POO

Este proyecto es una implementación avanzada del clásico juego **Buscaminas** en consola, desarrollado en Java utilizando el IDE Eclipse. La aplicación introduce una mecánica de juego simultánea con dos niveles de dificultad y reglas de derrota variables, aplicando estrictamente principios de Programación Orientada a Objetos.

## 📋 Descripción del Proyecto

El objetivo principal es demostrar el dominio de conceptos de POO (Herencia, Polimorfismo, Encapsulamiento) y patrones de diseño (MVC). El juego presenta dos tableros (Nivel 1 y Nivel 2) que el jugador debe resolver simultáneamente.

### 🚀 Características Principales

* **Doble Tablero Simultáneo:** Visualización en consola de dos matrices de 10x10.
* **Reglas de Dificultad Variables (Polimorfismo):**
    * **Nivel 1:** Muerte súbita (se pierde al explotar 1 mina).
    * **Nivel 2:** Tolerancia de fallo (se permite explotar 1 mina; se pierde a la segunda).
* **Banderas:** El jugador puede marcar casillas sospechosas para evitar abrirlas por error.
* **Recursividad:** Algoritmo para descubrir automáticamente áreas vacías (sin minas adyacentes).
* **Persistencia de Datos:** Sistema para Guardar (`G`) y Cargar partidas utilizando serialización de objetos.
* **Condición de Victoria:** El juego detecta automáticamente cuando ambos niveles han sido limpiados correctamente.

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java 
* **IDE:** Eclipse
* **Control de Versiones:** Git & GitHub
* **Testing:** JUnit 5 (validación de reglas del Nivel 2)

## 📂 Estructura del Proyecto (MVC)

* `com.buscaminas.modelo`: Clases de datos (`Tablero`, `Casilla`, `Jugador`) y lógica de herencia.
* `com.buscaminas.controlador`: Lógica de negocio (`JuegoController`).
* `com.buscaminas.vista`: Interacción vía consola (`ConsolaVista`).
* `com.buscaminas.excepciones`: Manejo de errores personalizados.
* `com.buscaminas.interfaces`: Contratos de comportamiento.
* `com.buscaminas.test`: Pruebas unitarias.

## 🎮 Instrucciones de Ejecución

### Pasos para jugar
1.  Ejecuta el archivo `Main.java` en el paquete `com.buscaminas.main`.
2.  Sigue las instrucciones en la consola.

### 🕹️ Controles y Comandos

El juego funciona mediante comandos de texto. El formato general es: `[NIVEL] [FILA] [COLUMNA] [ACCIÓN OPCIONAL]`

| Acción | Comando | Ejemplo | Descripción |
| :--- | :--- | :--- | :--- |
| **Descubrir** | `Nivel Fila Columna` | `1 A 5` | Abre la casilla A5 del Nivel 1. |
| **Poner Bandera** | `Nivel Fila Columna B` | `2 C 0 B` | Pone una bandera (P) en C0 del Nivel 2. |
| **Quitar Bandera** | `Nivel Fila Columna B` | `2 C 0 B` | Si ya hay bandera, la quita. |
| **Guardar** | `G` | `G` | Guarda la partida y sale. |

* **Nivel:** `1` o `2`
* **Fila:** Letra (`A` - `J`)
* **Columna:** Número (`0` - `9`)

## 🧪 Pruebas Unitarias

El proyecto incluye pruebas JUnit para validar la regla de las "2 vidas" en el Nivel 2.
Para ejecutarlas: `Click derecho en BuscaminasTest.java` > `Run As` > `JUnit Test`.

## ✒️ Autor
* **Nombre:** [Tito Esteban Vera Sotomayor]
* **Asignatura:** Programación Orientada a Objetos
* **Institución:** Universidad Politécnica Salesiana