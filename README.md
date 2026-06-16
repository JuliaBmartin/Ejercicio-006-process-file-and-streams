# Procesamiento de Archivos y Streams en Java (Bloque 1)

Este proyecto es un ejercicio práctico de **Java SE 17** enfocado en la lectura de archivos, validación de datos mediante excepciones personalizadas y el uso avanzado de la API de **Streams**.

## 🚀 Funcionalidades

- **Lectura de archivos:** Procesa archivos de texto (CSV) que utilizan dos puntos (`:`) como delimitador.
- **Validaciones de formato:**
    - Detecta si el nombre es obligatorio.
    - Valida que la línea contenga exactamente los 3 campos requeridos (`Nombre:Ciudad:Edad`).
    - Maneja errores de formato mediante una excepción personalizada `InvalidLineFormatException`.
- **Procesamiento con Streams API:**
    - **Filtrado por edad:** Selecciona personas menores de 25 años (excluyendo aquellas con edad 0).
    - **Filtrado por nombre:** Elimina de la vista los registros cuyos nombres comienzan con la letra 'A'.
    - **Búsqueda por ciudad (Optional):**
        - Localiza la primera persona menor de 25 años que viva en **Madrid**.
        - Localiza la primera persona que viva en **Barcelona**.
- **Resumen de carga:** Al finalizar, muestra el total de registros cargados correctamente y el total de líneas con errores.

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Maven**
- **Java Streams API**
- **NIO.2 (Files & Path)** para una lectura de archivos eficiente.

## 📁 Estructura del Proyecto

- `src/main/java/Ejercicio1/Person.java`: Modelo (POJO) con los atributos `name`, `town` y `age`.
- `src/main/java/Ejercicio1/CsvValidations.java`: Clase principal con la lógica de lectura, validación y filtrado por Streams.
- `src/main/java/Ejercicio1/InvalidLineFormatException.java`: Excepción propia para reportar errores de línea.
- `src/main/java/Ejercicio1/App.java`: Clase de entrada que recibe la ruta del archivo por consola.

## 📝 Ejemplo de Entrada (`Fichero.csv`)
```text
Jesús:Logroño:49
Andrés:Madrid:19
Laura Sáenz::23
Popo::0
Fernando:Zaragoza
Sergio
:Sevilla:36
```

## ⚙️ Ejecución

La aplicación requiere pasar la ruta del archivo como argumento de línea de comandos:

```bash
java -cp target/block1-process-file-and-streams-1.0-SNAPSHOT.jar Ejercicio1.App src/main/resources/Fichero.csv
```

---
*Ejercicio realizado para profundizar en el manejo de flujos de datos y robustez en la entrada de datos en Java.*
