package org.fx.modelo.interno;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class Robot extends Elemento{
    protected int valor;
    protected int velocidad;

    public Robot(int fila, int columna) {
        super(fila, columna);
        tipo = TipoElemento.ROBOT;
    }

    public abstract int[] proximoMovimiento(int filJugador, int colJugador, List<int[]> noDisponibles);

    protected int[] moverHaciaJugador(int filJugador, int colJugador, List<int[]> noDisponibles, int velocidad) {
        int filaActual = super.fila;
        int colActual = super.columna;
        int [] destino = new int []{filaActual, colActual};

        // Se movera de velocidad veces 1 bloque por turno. Esto asegura el tener todas las posibilidades.
        for (int i = 1; i <= velocidad; i++) {
            List<int[]> movimientos = BestMovimiento(filaActual, colActual, filJugador, colJugador);
            int mejorDist = this.distanciaA(filJugador, colJugador);
            Elemento pos = new Elemento(0, 0);

            for (int[] mov : movimientos) {
                if (!movimientoPosible(noDisponibles,mov))
                    continue;

                pos.mover(mov[0], mov[1]);

                int dist = pos.distanciaA(filJugador, colJugador);
                if (dist < mejorDist) {
                    destino = mov;
                    mejorDist = dist;
                }
            }
            filaActual = destino[0];
            colActual = destino[1];

        }

        return destino;
    }

    private List<int[]> BestMovimiento(int fila, int columna, int filaJugador, int colJugador) {
        List<int[]> movimientos = new ArrayList<>();

        int deltaFila = Integer.compare(filaJugador - fila, 0);
        int deltaColumna = Integer.compare(colJugador - columna, 0);

        int nuevaFila = fila +  deltaFila;
        int nuevaCol = columna + deltaColumna;

        movimientos.add(new int[] { nuevaFila, nuevaCol }); // diagonal preferida
        if (deltaFila == 0 && deltaColumna != 0) { //Movimiento si el jugador esta ubicado horizontalmente del robot
            movimientos.add(new int[] { fila +1 , nuevaCol });
            movimientos.add(new int[] { fila -1 , nuevaCol });
        }else if (deltaFila != 0 && deltaColumna == 0) { // Movimiento si el jugador esta ubicado verticalmente del robot
            movimientos.add(new int[] { nuevaFila , columna +1});
            movimientos.add(new int[] { nuevaFila , columna -1});
        }else{
            movimientos.add(new int[] { fila, nuevaCol }); // horizontal
            movimientos.add(new int[] { nuevaFila, columna }); // vertical
        }

        return movimientos;
    }

    private boolean movimientoPosible(List<int[]> noDisponibles, int[] movimiento){
        for (int[] noDisp : noDisponibles) {
            if (Arrays.equals(noDisp, movimiento)){
                return false;
            }
        }
        return true;
    }

    public int getValor(){
        return valor;
    }

    public int getVelocidad(){
        return velocidad;
    }

}