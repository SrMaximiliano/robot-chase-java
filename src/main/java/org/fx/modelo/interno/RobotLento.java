package org.fx.modelo.interno;

import java.util.List;

public class RobotLento extends Robot {

    public RobotLento(int fila, int columna) {
        super(fila, columna);
        valor = 10;
        velocidad = 1;
    }

    @Override
    public int[] proximoMovimiento(int filJugador, int colJugador, List<int[]> noDisponibles) {
        return moverHaciaJugador(filJugador, colJugador, noDisponibles, velocidad);
    }
}

