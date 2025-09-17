package org.fx.vista.interno;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MenuInicio {
    private TextField campoFilas;
    private TextField campoColumnas;
    private Button botonIniciar;
    private Scene escena;

    public MenuInicio(Stage stage, String mensajePostJuego, String filas, String columnas) {
        Label mensaje = new Label("Welcome to the game of catching robots!");
        Label mensajePost = new Label(""+ mensajePostJuego);
        Label labelFilas = new Label("Number of rows:");
        campoFilas = new TextField(filas);
        Label labelColumnas = new Label("Number of columns:");
        campoColumnas = new TextField(columnas);
        botonIniciar = new Button("Start");

        VBox layout = new VBox(10, mensaje, mensajePost,  labelFilas, campoFilas, labelColumnas, campoColumnas, botonIniciar);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        escena = new Scene(layout, 350, 300);
        stage.setTitle("Start");
        stage.setScene(escena);
        stage.show();
    }

    public Button getBotonIniciar() {
        return botonIniciar;
    }

    public String getFilas() throws NumberFormatException {
        return campoFilas.getText();
    }

    public String getColumnas() throws NumberFormatException {
        return campoColumnas.getText();
    }
}
