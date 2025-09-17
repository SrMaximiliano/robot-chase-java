package org.fx.modelo.interno;

import java.util.List;

public class Tablero {
    Elemento[][] tablero;
    int filas;
    int columnas;

    // Rellena la matriz con los elementos obtenidos de las distintas listas.
    @SafeVarargs
    private void rellenarTablero(List<? extends Elemento>... elementos) {
        for (List<? extends Elemento> lista : elementos) {
            for (Elemento elem : lista) {
                int col = elem.getColumna();
                int fil = elem.getFila();
                this.tablero[fil][col] = elem;
            }

        }
    }

    @SafeVarargs
    public Tablero(int filas, int columnas, List<? extends Elemento>... elementos) {
        this.tablero = new Elemento[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                this.tablero[i][j] = null;
            }
        }
        rellenarTablero(elementos);
        this.filas = filas;
        this.columnas = columnas;
    }


    // Retorna la instancia de Elemento que estaba originalmente en el destino.
    public Elemento moverElemento(Elemento elemOrigen, int filDestino, int colDestino) {
        int fil = elemOrigen.getFila();
        int col = elemOrigen.getColumna();

        if ((fil >= this.filas || col >= this.columnas)
                || !(this.tablero[fil][col].equals(elemOrigen))) {
            throw new IllegalArgumentException("El elemento no está dentro de la tabla");
        }

        if (filDestino >= this.filas || colDestino >= this.columnas) {
            throw new IllegalArgumentException("Se intenta mover el elemento fuera del tablero");
        }

        this.tablero[fil][col] = null;

        elemOrigen.mover(filDestino, colDestino);
        Elemento elemDestino = this.tablero[filDestino][colDestino];
        this.tablero[filDestino][colDestino] = elemOrigen;

        return elemDestino;
    }

    // Retorna la instancia de Elemento que estaba originalmente en el destino.
    public Elemento moverElemento(int filOrigen, int colOrigen, int filDestino, int colDestino) {
        if (filOrigen >= this.filas || colOrigen >= this.columnas) {
            throw new IllegalArgumentException("la instancia de Elemento se encuentra fuera de la tabla");
        }
        if (filDestino >= this.filas || colDestino >= this.columnas) {
            throw new IllegalArgumentException("Se intenta mover la instancia de Elemento fuera de la tabla");
        }

        Elemento elem = this.tablero[filOrigen][colOrigen];
        return moverElemento(elem, filDestino, colDestino);
    }

    public boolean posicionValida(int fila, int columna) {
        return (fila >= 0 && fila < this.filas && columna >= 0 && columna < this.columnas);
    }

    public Elemento getElemento(int fila, int columna) {
        if (fila >= this.filas || columna >= this.columnas) {
            throw new IllegalArgumentException("Esta intentando obtener un elemento fuera del tablero");
        }
        return this.tablero[fila][columna];
    }

    public void setElemento(int fila, int columna, Elemento elemento) {
        if (fila >= this.filas || columna >= this.columnas) {
            throw new IllegalArgumentException("Esta intentando modificar un elemento fuera del tablero");
        }
        this.tablero[fila][columna] = elemento;
    }

    public int getFila() {
        return this.filas;
    }
    public int getColumna() {
        return this.columnas;
    }

}
