package org.fx.modelo;

import org.fx.modelo.interno.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Nivel {
    private int nivel;
    private final List<Jugador> jugador;
    private Tablero tablero;
    private EstadoJuego estadoJuego;
    private List<Robot> robots;
    private List<Diamante> diamante;
    private int cantidadDiamantes;
    private int cantidadRobots;
    private final int filas;
    private final int columnas;
    private int puntuacion;

    public Nivel(int filas, int columnas) {
        this.nivel = 1;
        this.robots = new ArrayList<>();
        this.diamante = new ArrayList<>();
        this.jugador = new ArrayList<>();
        jugador.add(new Jugador(filas / 2, columnas / 2, 1));
        this.filas = filas;
        this.columnas = columnas;
        this.puntuacion = 0;
        // esto despues se randomiza
        robots.add(new RobotRapido(0, 0));
        robots.add(new RobotLento(0, 0));
        diamante.add(new Diamante(0, 0));
        diamante.add(new Diamante(0, 0));
        diamante.add(new Diamante(0, 0));
        diamante.add(new Diamante(0, 0));
    }

    public void inicializar() {
        Jugador player = jugador.getFirst();
        player.mover(filas / 2, columnas / 2);
        randomizarPosicion(this.diamante, this.robots);
        cantidadRobots = robots.size();
        cantidadDiamantes = diamante.size();
        this.estadoJuego = EstadoJuego.JUGANDO;
        this.tablero = new Tablero(this.filas, this.columnas, this.robots, this.diamante, this.jugador);
    }

    public Runnable reiniciar() {
        this.puntuacion = 0;
        this.nivel = 1;
        robots = new ArrayList<>();
        robots.add(new RobotRapido(0, 0));
        robots.add(new RobotLento(0, 0));
        jugador.getFirst().setTpSeguro(1);
        inicializar();
        return null;
    }

    public void subirDeNivel() {
        this.nivel++;
        Jugador player = jugador.getFirst();
        player.setTpSeguro(player.getTpSeguro() + 1);

        Random rand = new Random();

        for (int i = 0; i < this.nivel + 1; i++) {
            if (rand.nextInt(2) == 0) {
                robots.add(new RobotRapido(0, 0));
            } else {
                robots.add(new RobotLento(0, 0));
            }
        }

        inicializar();
    }

    @SafeVarargs
    private void randomizarPosicion(List<? extends Elemento>... elementos) {
        List<Elemento> posicionesUsadas = new ArrayList<>();
        posicionesUsadas.add(jugador.getFirst());
        Random rand = new Random();

        for (List<? extends Elemento> lista : elementos) {
            for (Elemento elem : lista) {
                do {
                    int newFila = rand.nextInt(this.filas);
                    int newCol = rand.nextInt(this.columnas);
                    elem.mover(newFila, newCol);
                } while (!posicionVacia(posicionesUsadas, elem));

                posicionesUsadas.add(elem);
            }
        }
    }

    private boolean posicionVacia(List<? extends Elemento> posicionesUsadas, Elemento elemento) {
        for (var posicionUsada : posicionesUsadas) {
            // TipoElemento tipo_elem = elemento.getTipo();

            if (elemento.mismaPosicion(posicionUsada)) {
                return false;
            } else if (elemento.getTipo() == TipoElemento.DIAMANTE && posicionUsada.getTipo() == TipoElemento.DIAMANTE
                    && elemento.distanciaA(posicionUsada) <= 3) {
                return false;
            }
        }

        return true;
    }

    public boolean hayDiamantes() {
        return cantidadDiamantes > 0;
    }

    public void DisminuirRobots(int robots_explotados) {
        this.cantidadRobots -= robots_explotados;
    }

    public boolean hayRobots() {
        return cantidadRobots > 0;
    }

    public Tablero getTablero() {
        return this.tablero;
    }

    public int getNivel() {
        return this.nivel;
    }

    public int getPuntuacion() {
        return this.puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public Jugador getJugador() {
        return jugador.getFirst();
    }

    public void ganarNivel() {
        this.estadoJuego = EstadoJuego.VICTORIA;
    }

    public void perderNivel() {
        this.estadoJuego = EstadoJuego.DERROTA;
    }

    public EstadoJuego getEstadoJuego() {
        return this.estadoJuego;
    }

    public int getCantidadDiamantes() {
        return this.cantidadDiamantes;
    }

    public void setCantidadDiamantes(int cantidadDiamantes) {
        this.cantidadDiamantes = cantidadDiamantes;
    }

    public List<Robot> getRobots() {
        return this.robots;
    }

    public void recogerDiamante(Diamante d) {
        this.puntuacion += d.getValor();
        this.cantidadDiamantes--;

        if (this.cantidadDiamantes == 0) {
            ganarNivel();
        }
    }

}
