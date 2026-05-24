package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Etiqueta principal del formulario
        Label titulo = new Label("Selecciona un país:");

        // ComboBox para mostrar una lista desplegable de países
        ComboBox<String> comboPaises = new ComboBox<>();

        // Añado varios países a la lista desplegable
        comboPaises.getItems().addAll(
                "España",
                "Francia",
                "Italia",
                "Alemania",
                "Portugal"
        );

        // Selecciono España por defecto para que no aparezca vacío al iniciar
        comboPaises.setValue("España");

        // Botón para confirmar la selección del país
        Button botonMostrar = new Button("Mostrar país seleccionado");

        // Etiqueta donde se mostrará el resultado
        Label resultado = new Label("País seleccionado: ");

        // Evento que se ejecuta al pulsar el botón
        botonMostrar.setOnAction(event -> {
            String paisSeleccionado = comboPaises.getValue();
            resultado.setText("País seleccionado: " + paisSeleccionado);
        });

        // VBox organiza todos los elementos en vertical
        VBox root = new VBox(15);
        root.getChildren().addAll(titulo, comboPaises, botonMostrar, resultado);

        // Estilo para centrar los elementos y añadir margen interior
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Ajusto el ancho de la lista desplegable
        comboPaises.setMaxWidth(220);

        // Creo la escena principal
        Scene scene = new Scene(root, 450, 250);

        // Configuro y muestro la ventana
        stage.setTitle("Ejercicio 12 - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}