package com.buscaminas.modelo;

public class TableroNivel2 extends Tablero {
    private static final long serialVersionUID = 1L;

    public TableroNivel2(int minasTotales) {
        super(minasTotales);
    }

    @Override
    public int getLimiteMinasParaPerder() {
        return 2; 
    }
}