package com.example;

public class EstructurasDeRepeticion {

    public static void ejemploWhile() {
        System.out.println("Bucle While");
        int i = 1;
        while (i <= 3) {
            System.out.println(i);
            i++;
        }
    }

    public static void ejemploDoWhile() {
        System.out.println("Bucle Do-While");
        int i = 1;
        do {
            System.out.println(i);
            i++;
        } while (i <= 3);
    }
 
    public static void ejemploForClasico() {
        System.out.println("Bucle For Clásico");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i);
        }
    }

    public static void ejemploForAnidado() {
        System.out.println("Bucle For Anidado");
        for (int i = 1; i <= 2; i++) {
            for (int j = 1; j <= 2; j++) {
                System.out.println("i: " + i + ", j: " + j);
            }
        }
    }

    public static void ejemploBreakContinue() {
        System.out.println("Break y Continue ");
        for (int i = 1; i <= 5; i++) {
            if (i == 2) continue; // Salta el 2
            if (i == 4) break;    // Se detiene en el 4
            System.out.println(i);
        }
    }

    public static void ejemploEtiquetas() {
        System.out.println("Etiquetas con Break ");
        externo: // Esta es la etiqueta
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) break externo; // Rompe el bucle exterior
                System.out.println("i=" + i + " j=" + j);
            }
        }
    }
}