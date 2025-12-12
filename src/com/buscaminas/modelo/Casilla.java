package com.buscaminas.modelo;

import java.io.Serializable;

public class Casilla implements Serializable {
    private static final long serialVersionUID = 1L;
    private boolean esMina;
    private boolean estaDescubierta;
    private int numeroMinasAlrededor;

    public Casilla() {
        this.esMina = false;
        this.estaDescubierta = false;
        this.numeroMinasAlrededor = 0;
    }

    public boolean esMina() { return esMina; }
    public void setMina(boolean esMina) { this.esMina = esMina; }
    
    public boolean estaDescubierta() { return estaDescubierta; }
    public void setDescubierta(boolean descubierta) { this.estaDescubierta = descubierta; }

    public int getNumeroMinasAlrededor() { return numeroMinasAlrededor; }
    public void setNumeroMinasAlrededor(int numero) { this.numeroMinasAlrededor = numero; }

    @Override
    public String toString() {
        if (!estaDescubierta) return ".";
        if (esMina) return "X";
        if (numeroMinasAlrededor == 0) return "-";
        return String.valueOf(numeroMinasAlrededor);
    }
}