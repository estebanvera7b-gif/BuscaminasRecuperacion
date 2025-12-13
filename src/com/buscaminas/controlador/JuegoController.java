package com.buscaminas.controlador;

import com.buscaminas.interfaces.IControladorJuego;
import com.buscaminas.modelo.*;
import com.buscaminas.excepciones.ExcepcionJuego;
import java.io.*;

public class JuegoController implements IControladorJuego, Serializable {
    private static final long serialVersionUID = 1L;
    
    private Tablero tableroNivel1;
    private Tablero tableroNivel2;
    private Jugador jugador;
    private int minasExplotadasNivel2;
    private boolean juegoTerminado;
    private boolean victoria; 

    public JuegoController() {
        tableroNivel1 = new TableroNivel1(10);
        tableroNivel2 = new TableroNivel2(10);
        jugador = new Jugador("Jugador1");
        minasExplotadasNivel2 = 0;
        juegoTerminado = false;
        victoria = false;
    }

    @Override
    public void alternarBandera(int nivel, int fila, int col) throws ExcepcionJuego {
        if (juegoTerminado) throw new ExcepcionJuego("Juego terminado.");
        Tablero t = (nivel == 1) ? tableroNivel1 : tableroNivel2;
        validarCoordenadas(fila, col);
        
        Casilla c = t.getCasilla(fila, col);
        if (c.estaDescubierta()) throw new ExcepcionJuego("No puedes poner bandera en una casilla descubierta.");
        
        // Alternar estado: Si tiene bandera la quita, si no, la pone
        c.setBandera(!c.esBandera());
    }

    @Override
    public void descubrirCasilla(int nivel, int fila, int col) throws ExcepcionJuego {
        if (juegoTerminado) throw new ExcepcionJuego("Juego terminado.");
        Tablero tableroActual = (nivel == 1) ? tableroNivel1 : tableroNivel2;
        validarCoordenadas(fila, col);

        Casilla casilla = tableroActual.getCasilla(fila, col);

        if (casilla.esBandera()) throw new ExcepcionJuego("Hay una bandera aquí. Quítala antes de descubrir.");
        if (casilla.estaDescubierta()) throw new ExcepcionJuego("Casilla ya descubierta.");

        if (casilla.esMina()) {
            casilla.setDescubierta(true);
            manejarExplosion(nivel, tableroActual);
        } else {
            tableroActual.revelarVecinos(fila, col);
            verificarVictoria(); // Comprobar si ganó tras el movimiento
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

    private void verificarVictoria() {
        if (tableroCompleto(tableroNivel1) && tableroCompleto(tableroNivel2)) {
            juegoTerminado = true;
            victoria = true;
            System.out.println("🎉 ¡FELICIDADES! Has completado ambos niveles.");
        }
    }

    private boolean tableroCompleto(Tablero t) {
       
        for(int i=0; i<10; i++) {
            for(int j=0; j<10; j++) {
                Casilla c = t.getCasilla(i, j);
                if (!c.esMina() && !c.estaDescubierta()) {
                    return false; 
                }
            }
        }
        return true;
    }

    private void validarCoordenadas(int f, int c) {
        if (f < 0 || f >= 10 || c < 0 || c >= 10) throw new IllegalArgumentException("Fuera de rango");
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
    @Override public boolean isVictoria() { return victoria; }
    @Override public Tablero getTablero1() { return tableroNivel1; }
    @Override public Tablero getTablero2() { return tableroNivel2; }
    public Jugador getJugador() { return jugador; }
}