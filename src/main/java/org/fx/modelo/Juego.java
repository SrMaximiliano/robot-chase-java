package org.fx.modelo;

import org.fx.modelo.interno.*;
import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.min;

//Una clase de utilidad o Utility class.
public final class Juego {

    private Juego() {
    }

    // Se activa cuando se mueve al jugador con una tecla.
    public static void moverJugador(int direccion, Nivel nivel_actual) {
        Tablero tablero_actual = nivel_actual.getTablero();
        Jugador player = nivel_actual.getJugador();
        int fil = player.getFila();
        int col = player.getColumna();

        int filDestino = fil;
        int colDestino = col;

        switch (direccion) {
            case 0:
                colDestino = col - 1;
                break; // izquierda
            case 1:
                filDestino = fil - 1;
                break; // arriba
            case 2:
                colDestino = col + 1;
                break; // derecha
            case 3:
                filDestino = fil + 1;
                break; // abajo
            case 4:
                filDestino = fil - 1;
                colDestino = col - 1;
                break; // diagonal arriba-izquierda
            case 5:
                filDestino = fil - 1;
                colDestino = col + 1;
                break; // diagonal arribaderecha
            case 6:
                filDestino = fil + 1;
                colDestino = col + 1;
                break; // diagonal abajo-derecha
            case 7:
                filDestino = fil + 1;
                colDestino = col - 1;
                break; // diagonal abajo-izquierda
            default:
                return; // nada
        }

        if (!tablero_actual.posicionValida(filDestino, colDestino)) {
            return; // por si se quiere ir afuera no puede
        }

        Elemento elemDestino = tablero_actual.moverElemento(player, filDestino, colDestino);
        if (elemDestino == null) {
            return;
        }

        TipoElemento tipo_destino = elemDestino.getTipo();

        if (tipo_destino == TipoElemento.DIAMANTE) {
            nivel_actual.recogerDiamante((Diamante) elemDestino);
        } else if (tipo_destino == TipoElemento.ROBOT || tipo_destino == TipoElemento.FUEGO) {
            tablero_actual.setElemento(filDestino, colDestino, elemDestino);
            nivel_actual.perderNivel();
        }
    }

    public static void moverRobots(Nivel nivel_actual) {
        List<Robot> robots = nivel_actual.getRobots();
        Tablero tablero_actual = nivel_actual.getTablero();
        int filas = tablero_actual.getFila();
        int columnas = tablero_actual.getColumna();

        Jugador player = nivel_actual.getJugador();
        int filaJugador = player.getFila();
        int columnaJugador = player.getColumna();

        for (Robot robot : new ArrayList<>(robots)) {
            if (tablero_actual.getElemento(robot.getFila(), robot.getColumna()) != robot) {
                continue;
            }

            List<int[]> noDisponibles = new ArrayList<>();
            int[] destino = robot.proximoMovimiento(filaJugador, columnaJugador, noDisponibles);
            Elemento elem = tablero_actual.getElemento(destino[0], destino[1]);

            while (elem != null && elem.getTipo() == TipoElemento.DIAMANTE) {
                noDisponibles.add(destino);
                destino = robot.proximoMovimiento(filaJugador, columnaJugador, noDisponibles);
                elem = tablero_actual.getElemento(destino[0], destino[1]);
            }

            int filaDestino = min(destino[0], filas - 1);
            int columnaDestino = min(destino[1], columnas - 1);
            Elemento elementoDestino = tablero_actual.moverElemento(robot, filaDestino, columnaDestino);
            if (elementoDestino == null) {
                continue;
            }

            TipoElemento tipo_destino = elementoDestino.getTipo();

            if (tipo_destino == TipoElemento.ROBOT || tipo_destino == TipoElemento.FUEGO) { // Explotaron 2 o 1 robot.
                nivel_actual.setPuntuacion(nivel_actual.getPuntuacion() + robot.getValor());

                if (tipo_destino == TipoElemento.ROBOT) { // Explotaron 2 robots en vez de uno solo
                    nivel_actual.setPuntuacion(nivel_actual.getPuntuacion() + ((Robot) elementoDestino).getValor());
                    nivel_actual.DisminuirRobots(1);
                }

                tablero_actual.setElemento(filaDestino, columnaDestino, new Incendiada(filaDestino, columnaDestino));
                nivel_actual.DisminuirRobots(1);

                if (!nivel_actual.hayRobots()) {
                    nivel_actual.ganarNivel();
                }
            }

            if (player.mismaPosicion(robot)) {
                nivel_actual.perderNivel();
            }

        }
    }

    public static void tpRandomJugador(Nivel nivel_actual) {
        Jugador jugador = nivel_actual.getJugador();

        int fila = nivel_actual.getTablero().getFila();
        int columna = nivel_actual.getTablero().getColumna();

        int[] coordenadas = jugador.coordenadasAleatorias(fila, columna);
        tpJugador(coordenadas[0], coordenadas[1], false, nivel_actual, jugador);
    }

    public static void tpSeguroJugador(int x, int y, Nivel nivel_actual) {
        Jugador jugador = nivel_actual.getJugador();
        int fila = nivel_actual.getTablero().getFila();
        int columna = nivel_actual.getTablero().getColumna();
        int[] coordenadas = jugador.validarCoordenadasElegidas(x, y, fila, columna);
        tpJugador(coordenadas[0], coordenadas[1], true, nivel_actual, jugador);
    }

    private static void tpJugador(int x, int y, boolean seguro, Nivel nivel_actual, Jugador jugador) {
        Tablero tablero_actual = nivel_actual.getTablero();
        int fila = tablero_actual.getFila();
        int columna = tablero_actual.getColumna();

        int[] coordenadas = jugador.validarCoordenadasElegidas(x, y, fila, columna);
        Elemento destino = tablero_actual.moverElemento(jugador, coordenadas[0], coordenadas[1]);

        if (seguro) {
            jugador.setTpSeguro(jugador.getTpSeguro() - 1);
        }

        if (destino == null) {
            return;
        }

        TipoElemento tipo_destino = destino.getTipo();
        if (tipo_destino == TipoElemento.ROBOT || tipo_destino == TipoElemento.FUEGO) {
            nivel_actual.perderNivel();
            tablero_actual.setElemento(coordenadas[0], coordenadas[1], destino);

        } else if (destino.getTipo() == TipoElemento.DIAMANTE) {
            nivel_actual.setPuntuacion(nivel_actual.getPuntuacion() + ((Diamante) destino).getValor());
            nivel_actual.setCantidadDiamantes(nivel_actual.getCantidadDiamantes() - 1);
            if (!nivel_actual.hayDiamantes()) {
                nivel_actual.ganarNivel();
            }
        }
    }

}
