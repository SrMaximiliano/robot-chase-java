package org.fx.modelo.interno;

import java.util.Random;

public class Jugador extends Elemento {
    private int tpSeguro;

    public Jugador(int fila, int columna, int tpSeguro) {
        super(fila, columna);
        this.tpSeguro = tpSeguro;
        tipo = TipoElemento.JUGADOR;
    }

    public int[] coordenadasAleatorias(int filaMax, int columnaMax) {
        Random rand = new Random();
        int newFila = rand.nextInt(filaMax);
        int newCol = rand.nextInt(columnaMax);

        return new int[]{newFila, newCol};
    }

    //Pone dentro del tablero las coordenadas elegidas.
    public int[] validarCoordenadasElegidas(int fila, int columna, int filaMax, int columnaMax) {

        if (fila > filaMax) {
            fila = filaMax;
        }else if (fila < 0) {
            fila = 0;
        }

        if (columna > columnaMax) {
            columna = columnaMax;
        }else if (columna < 0) {
            columna = 0;
        }

        return new int[]{fila, columna};
    }

    public int getTpSeguro() {
        return tpSeguro;
    }

    public void setTpSeguro(int tpSeguro) {
        this.tpSeguro = tpSeguro;
    }

}