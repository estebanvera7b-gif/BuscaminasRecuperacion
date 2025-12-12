package com.buscaminas.test;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import com.buscaminas.controlador.JuegoController;
import com.buscaminas.modelo.Tablero;
import com.buscaminas.excepciones.ExcepcionJuego;

public class BuscaminasTest {
    private JuegoController juego;
    private Tablero t2;

    @Before
    public void setUp() {
        juego = new JuegoController();
        t2 = juego.getTablero2();
    }

    @Test
    public void testNivel2ResisteUnaMina() {
        
        int f = 0, c = 0;
        for(int i=0; i<10; i++) 
            for(int j=0; j<10; j++) 
                if(t2.getCasilla(i,j).esMina()) { f=i; c=j; break; }
        
        try {
           
            juego.descubrirCasilla(2, f, c);
            assertTrue(t2.getCasilla(f, c).estaDescubierta());
        } catch (ExcepcionJuego e) {
            fail("No debió terminar con la primera mina");
        }
    }
}