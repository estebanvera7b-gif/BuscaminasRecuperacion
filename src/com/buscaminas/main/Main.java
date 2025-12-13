package com.buscaminas.main;
// Main
import com.buscaminas.controlador.JuegoController;
import com.buscaminas.vista.ConsolaVista;
import com.buscaminas.excepciones.ExcepcionJuego;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        JuegoController juego = new JuegoController();
        ConsolaVista vista = new ConsolaVista();
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- BUSCAMINAS EXAMEN ---");
        System.out.println("Comandos:");
        System.out.println(" - Descubrir: [Nivel] [Fila] [Columna] (Ej: 1 A 5)");
        System.out.println(" - Bandera:   [Nivel] [Fila] [Columna] B (Ej: 1 A 5 B)");
        System.out.println(" - Guardar:   G");

        while (!juego.isJuegoTerminado()) {
            vista.mostrarTableros(juego.getTablero1(), juego.getTablero2());
            
            try {
                System.out.print("Comando: ");
                String linea = scanner.nextLine().trim();
                
                if (linea.equalsIgnoreCase("G")) {
                    juego.guardarPartida("partida.dat");
                    System.out.println("Partida Guardada.");
                    continue;
                }
                
                String[] partes = linea.split(" ");
              
                if (partes.length < 3) {
                    System.out.println("Formato incorrecto. Ej: 1 A 5");
                    continue;
                }

                int nivel = Integer.parseInt(partes[0]);
                int fila = partes[1].toUpperCase().charAt(0) - 'A';
                int col = Integer.parseInt(partes[2]);
                
               
                if (partes.length == 4 && partes[3].equalsIgnoreCase("B")) {
                    juego.alternarBandera(nivel, fila, col);
                    System.out.println("Bandera actualizada.");
                } else {
                  
                    juego.descubrirCasilla(nivel, fila, col);
                }

                if (juego.isVictoria()) {
                    System.out.println("¡JUEGO COMPLETADO CON ÉXITO!");
                    break;
                }

            } catch (ExcepcionJuego e) {
                System.out.println(">>> ALERTA: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error de entrada: Verifique formato (Ej: 1 A 5).");
            }
        }
        scanner.close();
    }
}