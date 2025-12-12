package com.buscaminas.controlador;

import com.buscaminas.interfaces.IControladorJuego;
import com.buscaminas.modelo.Tablero;
import com.buscaminas.modelo.TableroNivel1;
import com.buscaminas.modelo.TableroNivel2;
import com.buscaminas.modelo.Casilla;
import com.buscaminas.modelo.Jugador; 
import com.buscaminas.excepciones.ExcepcionJuego;
import java.io.*;

public class JuegoController implements IControladorJuego, Serializable {
    private static final long serialVersionUID = 1L;
    
    private Tablero tableroNivel1;
    private Tablero tableroNivel2;
    private Jugador jugador; 
    private int minasExplotadasNivel2;
    private boolean juegoTerminado;

    public JuegoController() {
      
        this.tableroNivel1 = new TableroNivel1(10);
        this.tableroNivel2 = new TableroNivel2(10);
        this.jugador = new Jugador("Jugador1");
        this.minasExplotadasNivel2 = 0;
        this.juegoTerminado = false;
    }

    @Override
    public void descubrirCasilla(int nivel, int fila, int col) throws ExcepcionJuego {
        if (juegoTerminado) throw new ExcepcionJuego("Juego terminado.");

        Tablero tableroActual = (nivel == 1) ? tableroNivel1 : tableroNivel2;
        
        if (fila < 0 || fila >= 10 || col < 0 || col >= 10) throw new IllegalArgumentException("Fuera de rango");

        Casilla casilla = tableroActual.getCasilla(fila, col);

        if (casilla.estaDescubierta()) throw new ExcepcionJuego("Casilla ya descubierta.");

        if (casilla.esMina()) {
            casilla.setDescubierta(true);
            manejarExplosion(nivel, tableroActual);
        } else {
            tableroActual.revelarVecinos(fila, col);
        }
    }

    private void manejarExplosion(int nivel, Tablero tableroActual) throws ExcepcionJuego {
        if (nivel == 1) {
            juegoTerminado = true;
            throw new ExcepcionJuego("¡BOOM! Perdiste en Nivel 1.");
        } else {
            minasExplotadasNivel2++;
            int limite = tableroActual.getLimiteMinasParaPerder();
            
            if (minasExplotadasNivel2 >= limite) {
                juegoTerminado = true;
                throw new ExcepcionJuego("¡BOOM! 2da mina en Nivel 2. Fin.");
            } else {
                System.out.println("¡Cuidado! Llevas 1 mina en Nivel 2.");
            }
        }
    }

    @Override
    public void guardarPartida(String archivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(this);
        }
    }
    
   
    public static JuegoController cargarPartida(String archivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            return (JuegoController) ois.readObject();
        }
    }

    @Override public boolean isJuegoTerminado() { return juegoTerminado; }
    @Override public Tablero getTablero1() { return tableroNivel1; }
    @Override public Tablero getTablero2() { return tableroNivel2; }
    
    public Jugador getJugador() {
        return jugador;
    }
}