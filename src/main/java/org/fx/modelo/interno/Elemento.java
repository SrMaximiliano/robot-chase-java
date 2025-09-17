package org.fx.modelo.interno;

public class Elemento{
    protected int fila;
    protected int columna;
    protected TipoElemento tipo = TipoElemento.VACIO;

    public Elemento(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }


    // Retorna true si se le da una instancia de Posicion con las mismas coordenadas
    public boolean mismaPosicion(Elemento otraElemento) {
        return (this.fila == otraElemento.getFila() && this.columna == otraElemento.getColumna());
    }

    public int getColumna() {
        return columna;
    }

    public int getFila() {
        return fila;
    }

    public void mover(int fila, int col) {
        this.fila = fila;
        this.columna = col;
    }

    public int distanciaA(int fila, int col){
        return Math.max(Math.abs(this.fila - fila), Math.abs(this.columna - col));
    }

    public int distanciaA(Elemento otra) {
        return Math.max(Math.abs(this.fila - otra.fila), Math.abs(this.columna - otra.columna));
    }

    public TipoElemento getTipo() {
        return tipo;
    }

}