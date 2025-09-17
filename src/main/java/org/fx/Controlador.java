package org.fx;

import org.fx.modelo.Juego;
import org.fx.modelo.Nivel;
import org.fx.vista.Vista;
import javafx.scene.input.KeyCode;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class Controlador {
    private Nivel niveles;
    private final Vista vista;
    private boolean esperandoTpSeguro = false;
    private int mejorPuntacion = 0;

    public Controlador(Vista vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.getMenuInicio().getBotonIniciar().setOnAction(e -> {
            try {
                int filas = Integer.parseInt(vista.getMenuInicio().getFilas());
                int columnas = Integer.parseInt(vista.getMenuInicio().getColumnas());

                if (filas > 9 && columnas > 9) {
                    niveles = new Nivel(filas, columnas);
                    niveles.inicializar();

                    vista.mostrarPantallaPrincipal(niveles, filas, columnas);
                    configurarControlesPantallaPrincipal();
                } else {
                    mostrarAlerta("Rows and columns must be greater than 9.");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta("Please enter valid numbers.");
            }
        });
    }

    private void volverAlMenuPrincipal() {
        String filas = vista.getMenuInicio().getFilas();
        String columnas = vista.getMenuInicio().getColumnas();
        vista.mostrarMenu("Highest Game Score: " + mejorPuntacion, filas, columnas);
        iniciar();
    }


    private void ejecutarTurno() {
        Juego.moverRobots(niveles);// aca sube de nivel si gana

        switch (niveles.getEstadoJuego()) {
            case DERROTA -> manejarDerrota();
            case VICTORIA -> niveles.subirDeNivel();
            case JUGANDO -> {
                // nada
            }
        }

        vista.getPantallaPrincipal().actualizarVista(false);
        vista.getPantallaPrincipal().requestFocusOnLayout();
    }

    private void configurarControlesPantallaPrincipal() {
        vista.getPantallaPrincipal().getEscena().setOnKeyPressed(event -> {
            KeyCode key = event.getCode();
            switch (key) {
                case UP -> Juego.moverJugador(1, niveles);
                case DOWN -> Juego.moverJugador(3, niveles);
                case LEFT -> Juego.moverJugador(0, niveles);
                case RIGHT -> Juego.moverJugador(2, niveles);
                default -> {
                    return;
                }
            }

            ejecutarTurno();
        });

        vista.getPantallaPrincipal().getBotonTpRandom().setOnAction(e -> {
            Juego.tpRandomJugador(niveles);
            vista.getPantallaPrincipal().requestFocusOnLayout();
            ejecutarTurno();
        });

        vista.getPantallaPrincipal().getBotonEsperar().setOnAction(e -> {
            ejecutarTurno();
        });

        vista.getPantallaPrincipal().getBotonTpSeguro().setOnAction(e -> {
            esperandoTpSeguro = !esperandoTpSeguro;

        });

        configurarClickEnCeldas();
    }

    private void configurarClickEnCeldas() {
        vista.getPantallaPrincipal().getGridPane().setOnMouseClicked(event -> {
            double x = event.getX();
            double y = event.getY();

            int celdaSize = vista.getPantallaPrincipal().getCeldaSize();
            int colClick = (int) (x / celdaSize);
            int filaClick = (int) (y / celdaSize);

            if (esperandoTpSeguro) {
                esperandoTpSeguro = false;

                Juego.tpSeguroJugador(filaClick, colClick, niveles);
                ejecutarTurno();
                return;
            }

            // Mover solo 1 celda
            int filaJugador = niveles.getJugador().getFila();
            int colJugador = niveles.getJugador().getColumna();

            int direccion = getDireccion(colClick, filaClick, colJugador, filaJugador);

            if (direccion != -1) {
                Juego.moverJugador(direccion, niveles);
                ejecutarTurno();
            }
        });
    }

    private static int getDireccion(int colClick, int filaClick, int colJugador, int filaJugador) {
        int difFila = filaClick - filaJugador;
        int difCol = colClick - colJugador;

        int dirFila = Integer.compare(difFila, 0);
        int dirCol = Integer.compare(difCol, 0);

        int direccion = -1;

        if (dirFila == -1 && dirCol == 0) {
            direccion = 1; // arriba
        } else if (dirFila == 1 && dirCol == 0) {
            direccion = 3; // abajo
        } else if (dirFila == 0 && dirCol == -1) {
            direccion = 0; // izquierda
        } else if (dirFila == 0 && dirCol == 1) {
            direccion = 2; // derecha
        } else if (dirFila == -1 && dirCol == -1) {
            direccion = 4; // diagonal arribaizquierda
        } else if (dirFila == -1 && dirCol == 1) {
            direccion = 5; // diagonal arribaderecha
        } else if (dirFila == 1 && dirCol == 1) {
            direccion = 6; // diagonal abajoderecha
        } else if (dirFila == 1 && dirCol == -1) {
            direccion = 7; // diagonal abajoizquierda
        }
        return direccion;
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Invalid entry");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void manejarDerrota() {
        int gameScore = niveles.getPuntuacion();
        if (gameScore > mejorPuntacion) {
            mejorPuntacion = gameScore;
        }
        vista.getPantallaPrincipal().actualizarVista(true);
        vista.getPantallaPrincipal().requestFocusOnLayout();
        vista.getPantallaPrincipal().getGridPane().requestFocus();

        vista.mostrarGameOverScreen(this::volverAlMenuPrincipal, niveles.reiniciar(), "" + gameScore);
    }

}