package com.buscaminas.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.buscaminas.controlador.JuegoController;
import com.buscaminas.modelo.Tablero;
import com.buscaminas.excepciones.ExcepcionJuego;

class BuscaminasTest {

    private JuegoController juego;
    private Tablero tableroNivel2;

    @BeforeEach
    void setUp() {
       
        juego = new JuegoController();
        tableroNivel2 = juego.getTablero2();
    }

    @Test
    void testNivel2SobrevivePrimeraMina() {
        System.out.println("--- Test: Nivel 2 Sobrevive 1 Mina ---");
        
        // 1. Buscamos manualmente dónde hay una mina en el Nivel 2
        int[] coordsMina = buscarMina(tableroNivel2);
        int fila = coordsMina[0];
        int col = coordsMina[1];

        System.out.println("Mina encontrada para el test en: " + fila + "," + col);

        // 2. Intentamos descubrir esa mina. 
        // NO debería lanzar excepción de fin de juego todavía.
        try {
            juego.descubrirCasilla(2, fila, col);
            System.out.println("✅ Éxito: El jugador sobrevivió a la primera explosión.");
        } catch (ExcepcionJuego e) {
            fail("El juego terminó prematuramente. En Nivel 2 no se debe perder con la primera mina. Error: " + e.getMessage());
        }
        
        // 3. Verificamos que la casilla esté descubierta 
        assertTrue(tableroNivel2.getCasilla(fila, col).estaDescubierta());
    }

    @Test
    void testNivel2PierdeConSegundaMina() {
        System.out.println("--- Test: Nivel 2 Pierde con 2 Minas ---");

        // 1. Buscamos dos minas distintas
        int[] mina1 = buscarMina(tableroNivel2);
        
        
        tableroNivel2.getCasilla(mina1[0], mina1[1]).setMina(false); 
        int[] mina2 = buscarMina(tableroNivel2);
        
        tableroNivel2.getCasilla(mina1[0], mina1[1]).setMina(true);

        try {
            // 2. Explotamos la primera mina 
            juego.descubrirCasilla(2, mina1[0], mina1[1]);
            
            // 3. Explotamos la segunda mina 
            System.out.println("Intentando explotar segunda mina...");
            
            assertThrows(ExcepcionJuego.class, () -> {
                juego.descubrirCasilla(2, mina2[0], mina2[1]);
            });
            
            System.out.println("✅ Éxito: El juego lanzó ExcepcionJuego al explotar la segunda mina.");

        } catch (ExcepcionJuego e) {
            if (!e.getMessage().contains("Segunda mina")) {
                fail("Falló en la primera mina, no debería: " + e.getMessage());
            }
        }
    }

    // Método auxiliar para espiar el tablero y encontrar minas para el test
    private int[] buscarMina(Tablero t) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (t.getCasilla(i, j).esMina() && !t.getCasilla(i, j).estaDescubierta()) {
                    return new int[] {i, j};
                }
            }
        }
        throw new RuntimeException("Error en test: No hay minas en el tablero.");
    }
}