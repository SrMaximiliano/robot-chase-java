package org.fx.vista.interno;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class VentanaPerder {

    public static void mostrar(Runnable volverAlMenu, Runnable reiniciar, String puntuacion) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("GAME OVER");

        Label mensaje = new Label("¡YOU LOST!");
        mensaje.setStyle("-fx-font-size: 20px;");
        Label mensajePost = new Label("Game Score: " + puntuacion);

        Button botonMenu = new Button("Go back to Menu");
        Button botonReintentar = new Button("Restart");

        botonMenu.setOnAction(e -> {
            popup.close();
            volverAlMenu.run();
        });

        botonReintentar.setOnAction(e -> {
            popup.close();
            if (reiniciar != null)
                reiniciar.run();
        });

        VBox layout = new VBox(5, mensaje, mensajePost, botonReintentar, botonMenu);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #dddddd;");

        Scene scene = new Scene(layout, 300, 150);
        popup.setScene(scene);
        popup.setResizable(false);
        popup.setOnCloseRequest(e -> {
            Platform.exit();
        });

        popup.showAndWait();
    }
}
