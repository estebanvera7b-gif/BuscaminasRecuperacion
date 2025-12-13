package com.buscaminas.modelo;
// Casilla
import java.io.Serializable;

public class Casilla implements Serializable {
    private static final long serialVersionUID = 1L;
    private boolean esMina;
    private boolean estaDescubierta;
    private boolean esBandera;
    private int numeroMinasAlrededor;

    public Casilla() {
        this.esMina = false;
        this.estaDescubierta = false;
        this.esBandera = false;
        this.numeroMinasAlrededor = 0;
    }

    // Getters y Setters
    public boolean esMina() { return esMina; }
    public void setMina(boolean esMina) { this.esMina = esMina; }
    
    public boolean estaDescubierta() { return estaDescubierta; }
    public void setDescubierta(boolean descubierta) { this.estaDescubierta = descubierta; }

    public boolean esBandera() { return esBandera; } 
    public void setBandera(boolean bandera) { this.esBandera = bandera; }

    public int getNumeroMinasAlrededor() { return numeroMinasAlrededor; }
    public void setNumeroMinasAlrededor(int numero) { this.numeroMinasAlrededor = numero; }

    @Override
    public String toString() {
        if (esBandera) return "P"; // Muestra una bandera
        if (!estaDescubierta) return ".";
        if (esMina) return "X";
        if (numeroMinasAlrededor == 0) return "-";
        return String.valueOf(numeroMinasAlrededor);
    }
}