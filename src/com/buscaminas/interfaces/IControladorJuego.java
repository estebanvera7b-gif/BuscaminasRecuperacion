package com.buscaminas.interfaces;

import com.buscaminas.excepciones.ExcepcionJuego;
import com.buscaminas.modelo.Tablero;
import java.io.IOException;

public interface IControladorJuego {
    void descubrirCasilla(int nivel, int fila, int col) throws ExcepcionJuego;
    // NUEVO MÉTODO AGREGADO:
    void alternarBandera(int nivel, int fila, int col) throws ExcepcionJuego;
    
    void guardarPartida(String archivo) throws IOException;
    boolean isJuegoTerminado();
    boolean isVictoria(); // Para saber si ganó
    Tablero getTablero1();
    Tablero getTablero2();
}