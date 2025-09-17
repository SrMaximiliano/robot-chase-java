package org.fx.vista;

import javafx.stage.Stage;

import org.fx.modelo.Nivel;
import org.fx.vista.interno.*;

public class Vista {
    private MenuInicio menuInicio;
    private Stage stage;
    private PantallaPrincipal pantallaPrincipal;

    public Vista(Stage stage) {
        this.stage = stage;
        this.menuInicio = new MenuInicio(stage, "", "10", "10");
    }

    public MenuInicio getMenuInicio() {
        return menuInicio;
    }

    public void mostrarMenu(String mensaje, String filas, String columnas) {
        this.menuInicio = new MenuInicio(this.stage, mensaje, filas, columnas);
    }

    public void mostrarPantallaPrincipal (Nivel niveles, int filas, int columnas) {
        this.pantallaPrincipal = new PantallaPrincipal(filas, columnas, niveles);
        this.stage.setScene(this.pantallaPrincipal.getEscena());
        this.pantallaPrincipal.requestFocusOnLayout();
    }

    public PantallaPrincipal getPantallaPrincipal() {
        return this.pantallaPrincipal;
    }

    public void mostrarGameOverScreen(Runnable volverAlMenu, Runnable reiniciar, String puntuacion){
        VentanaPerder.mostrar(volverAlMenu, reiniciar, puntuacion);
    }
}
