package org.fx.vista.interno;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Button;
import org.fx.modelo.Nivel;
import org.fx.modelo.interno.*;

public class PantallaPrincipal {
    private Scene escena;
    private Label textoTitulo;
    private Label textoNivel;
    private Label textoPuntuacion;
    private Label textoDiamantesRestantes;
    private final GridPane gridPane;
    private int celdaSize = 32;
    private final Nivel niveles;
    private final int filas;
    private final int columnas;
    private Button botonTpRandom;
    private Button botonTpSeguro;
    private Button botonEsperar;
    private final RenderImagenes render;
    private VBox layout;
    private static final int CELDA_MAX_TAM = 32;
    private static final int CELDA_MIN_TAM = 20;

    public PantallaPrincipal(int filas, int columnas, Nivel niveles) {
        this.filas = filas;
        this.columnas = columnas;
        this.niveles = niveles;
        int puntuacion = niveles.getPuntuacion();
        int nivel = niveles.getNivel();

        int maxBoardPx = 640;
        double sizeX = (double) maxBoardPx / columnas;
        double sizeY = (double) maxBoardPx / filas;
        this.celdaSize = (int) Math.max(CELDA_MIN_TAM, Math.min(CELDA_MAX_TAM, Math.min(sizeX, sizeY)));
        this.render = new RenderImagenes(celdaSize);

        inicializarTexto(nivel, puntuacion);
        HBox contenedorTitulo = new HBox(textoTitulo);
        HBox contenedorTexto = new HBox(30, textoNivel, textoPuntuacion, textoDiamantesRestantes);
        contenedorTitulo.setAlignment(Pos.CENTER);
        contenedorTexto.setAlignment(Pos.CENTER);

        HBox contenedorBotones = inicializarBotones();

        gridPane = new GridPane();
        gridPane.setGridLinesVisible(true);

        inicializarLayout( contenedorTitulo, contenedorTexto, contenedorBotones);
    }

    //Muestra el estado actual del tablero.
    public void actualizarVista(boolean perdido) {

        textoNivel.setText("Level: " + niveles.getNivel());
        textoPuntuacion.setText("Score: " + niveles.getPuntuacion());
        int diamantesRestantes = niveles.getCantidadDiamantes();
        textoDiamantesRestantes.setText("Diamonds left: " + diamantesRestantes);
        gridPane.getChildren().clear();

        int tpsSeguro = niveles.getJugador().getTpSeguro();
        botonTpSeguro.setText("Teleport Safely \n (Remaining: " + tpsSeguro + ")");
        botonTpSeguro.setDisable(tpsSeguro == 0);

        Tablero tablero = niveles.getTablero();
        int columJugador = niveles.getJugador().getColumna();
        int filaJugador = niveles.getJugador().getFila();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Elemento elemento = tablero.getElemento(i, j);
                gridPane.add(crearCelda(elemento, i, j, perdido, filaJugador, columJugador), j, i);
            }
        }
    }

    private void inicializarLayout(HBox contenedorTitulo, HBox contenedorTexto, HBox contenedorBotones){
        layout = new VBox(0, contenedorTitulo, contenedorTexto, gridPane, contenedorBotones);
        layout.setStyle("-fx-padding: 0;");
        layout.setAlignment(Pos.TOP_LEFT);
        layout.requestFocus();

        StackPane overlayPane = new StackPane(layout);

        escena = new Scene(overlayPane, columnas * celdaSize, filas * celdaSize + celdaSize * 4 + 48);

        actualizarVista(false);
    }

    private void inicializarTexto(int nivel, int puntuacion){
        textoTitulo = new Label("Robots");
        textoNivel = new Label("Level: " + nivel);
        textoPuntuacion = new Label("Score: " + puntuacion);
        textoDiamantesRestantes = new Label("Diamonds left: 0");
        aplicarEstilo(textoNivel);
        aplicarEstilo(textoPuntuacion);
        aplicarEstilo(textoDiamantesRestantes);
        aplicarEstilo(textoTitulo);
    }

    private HBox inicializarBotones(){
        botonTpRandom = new Button("Teleport Randomly");
        botonTpSeguro = new Button();
        botonEsperar = new Button("Wait for Robots");
        HBox contenedorBotones = new HBox(0, botonTpRandom, botonTpSeguro, botonEsperar);
        contenedorBotones.setAlignment(Pos.CENTER_LEFT);
        contenedorBotones.setPrefWidth(columnas * celdaSize);
        contenedorBotones.setMaxWidth(columnas * celdaSize);
        botonTpRandom.setPrefWidth((columnas * celdaSize) / 3.0);
        botonTpSeguro.setPrefWidth((columnas * celdaSize) / 3.0);
        botonEsperar.setPrefWidth((columnas * celdaSize) / 3.0);
        botonEsperar.setMinHeight(celdaSize * 4);
        botonTpRandom.setPrefHeight(celdaSize * 4);
        botonTpSeguro.setPrefHeight(celdaSize * 4);
        return contenedorBotones;
    }

    private StackPane crearCelda(Elemento elemento, int fila, int columna, boolean perdido, int filaJugador,
            int colJugador) {
        StackPane stack = new StackPane();
        Rectangle rect = new Rectangle(celdaSize, celdaSize);
        boolean esNegra = (fila + columna) % 2 != 0;

        if (!perdido || (fila == filaJugador && columna == colJugador)) {
            rect.setFill(esNegra ? Color.LIGHTSTEELBLUE : Color.LIGHTSLATEGREY);
        } else {
            rect.setFill(esNegra ? Color.GREY : Color.DIMGRAY);
        }

        stack.getChildren().add(rect);
        if (elemento != null) {
            TipoElemento tipo = elemento.getTipo();
            if (tipo == TipoElemento.JUGADOR) {
                stack.getChildren().add(render.getJugadorFrames());

            } else if (tipo == TipoElemento.ROBOT) {
                int velocidad = ((Robot) elemento).getVelocidad();
                if (velocidad == 1) {
                    stack.getChildren().add(render.getRobotLentoFrames());
                } else if (velocidad == 2) {
                    stack.getChildren().add(render.getRobotRapidoFrames());
                }

            } else if (tipo == TipoElemento.DIAMANTE) {
                stack.getChildren().add(render.getDiamanteFrames());

            } else if (tipo == TipoElemento.FUEGO) {
                stack.getChildren().add(render.getIncendiadaFrames());
            }
        }

        if (perdido && (fila != filaJugador || columna != colJugador)) {
            ColorAdjust grayscale = new ColorAdjust();
            grayscale.setSaturation(-2.0);
            stack.setEffect(grayscale);
        }

        return stack;
    }



    private void aplicarEstilo(Label label) {
        label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
    }
    public Scene getEscena() {
        return escena;
    }

    public Button getBotonTpRandom() {
        return botonTpRandom;
    }

    public Button getBotonTpSeguro() {
        return botonTpSeguro;
    }

    public Button getBotonEsperar() {
        return botonEsperar;
    }

    public void requestFocusOnLayout() { // porque sino no me deja moverme despues de apretar el tp
        escena.getRoot().requestFocus();
    }

    public GridPane getGridPane() {
        return gridPane;
    }

    public int getCeldaSize() {
        return celdaSize;
    }


}
