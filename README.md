# Ejercicio 12 - JavaFX

## Descripción

Este proyecto corresponde al ejercicio 12 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear un formulario que permita seleccionar un país desde una lista desplegable `ComboBox` y mostrar el país seleccionado al pulsar un botón.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- IntelliJ IDEA

## Funcionamiento

La aplicación muestra una ventana con una lista desplegable de países y un botón.

El usuario puede seleccionar un país de la lista.

Al pulsar el botón, el programa muestra el país seleccionado en una etiqueta situada debajo.

## Países incluidos

- España
- Francia
- Italia
- Alemania
- Portugal

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: ventana principal de la aplicación.
- `Scene`: contenido visual de la ventana.
- `Label`: control utilizado para mostrar texto.
- `ComboBox`: lista desplegable para seleccionar una opción.
- `Button`: botón que ejecuta una acción.
- `setOnAction`: método utilizado para controlar el evento del botón.
- `getValue`: método que obtiene el elemento seleccionado del ComboBox.
- `setText`: método que cambia el texto de una etiqueta.
- `VBox`: layout que organiza los elementos en vertical.

## Estructura del proyecto

```text
Ejercicio12_JavaFX
 ├── pom.xml
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
