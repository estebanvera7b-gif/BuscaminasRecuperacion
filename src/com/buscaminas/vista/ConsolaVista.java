package com.buscaminas.vista;

import com.buscaminas.modelo.Tablero;
import java.util.Scanner;

public class ConsolaVista {
    private Scanner scanner = new Scanner(System.in);

    public void mostrarTableros(Tablero t1, Tablero t2) {
        System.out.println("\n   NIVEL 1 \t\t\t   NIVEL 2");
        System.out.println("   0 1 2 3 4 5 6 7 8 9 \t   0 1 2 3 4 5 6 7 8 9");
        
        for (int i = 0; i < 10; i++) {
            System.out.print((char)('A' + i) + "  ");
            for (int j = 0; j < 10; j++) System.out.print(t1.getCasilla(i, j) + " ");
            
            System.out.print("\t" + (char)('A' + i) + "  ");
            for (int j = 0; j < 10; j++) System.out.print(t2.getCasilla(i, j) + " ");
            System.out.println();
        }
    }

    public String pedirInput(String mensaje) {
        System.out.print(mensaje);
        return scanner.next();
    }
}