package com.buscaminas.main;

import com.buscaminas.controlador.JuegoController;
import com.buscaminas.vista.ConsolaVista;
import com.buscaminas.excepciones.ExcepcionJuego;

public class Main {
    public static void main(String[] args) {
        JuegoController juego = new JuegoController();
        ConsolaVista vista = new ConsolaVista();

        System.out.println("--- BUSCAMINAS EXAMEN ---");
        System.out.println("Instrucciones: Ingresa '1 A 5' (Nivel, Fila, Columna) o 'G' para guardar.");

        while (!juego.isJuegoTerminado()) {
            vista.mostrarTableros(juego.getTablero1(), juego.getTablero2());
            
            try {
                String input = vista.pedirInput("Comando: ");
                
                if (input.equalsIgnoreCase("G")) {
                    juego.guardarPartida("partida.dat");
                    System.out.println("Partida Guardada.");
                    continue;
                }
                
                int nivel = Integer.parseInt(input);
                String filaStr = vista.pedirInput(""); 
                String colStr = vista.pedirInput("");  
                
                int fila = filaStr.toUpperCase().charAt(0) - 'A';
                int col = Integer.parseInt(colStr);

                juego.descubrirCasilla(nivel, fila, col);

            } catch (ExcepcionJuego e) {
                System.out.println(">>> " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: Entrada inválida. Usa formato: 1 A 5");
                
            }
        }
    }
}