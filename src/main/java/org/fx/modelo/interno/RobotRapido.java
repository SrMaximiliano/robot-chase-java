package org.fx.modelo.interno;

import java.util.List;

public class RobotRapido extends Robot {

    public RobotRapido(int fila, int columna) {
        super(fila, columna);
        valor = 20;
        velocidad = 2;
    }
    @Override
    public int[] proximoMovimiento(int filJugador, int colJugador, List<int[]> noDisponibles) {
        return moverHaciaJugador(filJugador, colJugador, noDisponibles, velocidad);
    }
}
