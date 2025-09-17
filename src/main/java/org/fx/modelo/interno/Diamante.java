package org.fx.modelo.interno;

public class Diamante extends Elemento {
    public Diamante(int fila, int columna) {
        super(fila, columna);
        tipo = TipoElemento.DIAMANTE;
    }

    public int getValor(){
        return 100;
    }
}