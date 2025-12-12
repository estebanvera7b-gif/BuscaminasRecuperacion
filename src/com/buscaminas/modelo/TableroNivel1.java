package com.buscaminas.modelo;

public class TableroNivel1 extends Tablero {
    private static final long serialVersionUID = 1L;

    public TableroNivel1(int minasTotales) {
        super(minasTotales);
    }

    @Override
    public int getLimiteMinasParaPerder() {
        return 1; 
    }
}