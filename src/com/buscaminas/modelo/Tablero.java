package com.buscaminas.modelo;
//Tablero 
import java.io.Serializable;
import java.util.Random;

public abstract class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;
    protected Casilla[][] casillas;
    protected final int TAMANO = 10;
    protected int minasTotales;

    public Tablero(int minasTotales) {
        this.minasTotales = minasTotales;
        casillas = new Casilla[TAMANO][TAMANO];
        inicializarTablero();
        colocarMinas();
        calcularNumeros();
    }

    public abstract int getLimiteMinasParaPerder();

    private void inicializarTablero() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                casillas[i][j] = new Casilla();
            }
        }
    }

    private void colocarMinas() {
        Random random = new Random();
        int minasColocadas = 0;
        while (minasColocadas < minasTotales) {
            int fila = random.nextInt(TAMANO);
            int col = random.nextInt(TAMANO);
            if (!casillas[fila][col].esMina()) {
                casillas[fila][col].setMina(true);
                minasColocadas++;
            }
        }
    }

    private void calcularNumeros() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (!casillas[i][j].esMina()) {
                    casillas[i][j].setNumeroMinasAlrededor(contarMinasAlrededor(i, j));
                }
            }
        }
    }

    private int contarMinasAlrededor(int fila, int col) {
        int contador = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int f = fila + i;
                int c = col + j;
                if (f >= 0 && f < TAMANO && c >= 0 && c < TAMANO && casillas[f][c].esMina()) {
                    contador++;
                }
            }
        }
        return contador;
    }

  
    public void revelarVecinos(int fila, int col) {
        if (fila < 0 || fila >= TAMANO || col < 0 || col >= TAMANO) return;
        
        Casilla c = casillas[fila][col];
        if (c.estaDescubierta() || c.esMina() || c.esBandera()) return; // No abrir si hay bandera

        c.setDescubierta(true);

        if (c.getNumeroMinasAlrededor() == 0) {
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i != 0 || j != 0) {
                        revelarVecinos(fila + i, col + j);
                    }
                }
            }
        }
    }

    public Casilla getCasilla(int fila, int col) {
        return casillas[fila][col];
    }
}