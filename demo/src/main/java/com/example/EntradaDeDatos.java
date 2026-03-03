package com.example;

import java.util.Scanner;

public class EntradaDeDatos {

    public static void leerVariosTipos() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numero = sc.nextInt();

        System.out.print("Ingrese un número decimal: ");
        double decimal = sc.nextDouble();

        System.out.print("Ingrese una palabra: ");
        String palabra = sc.next();

        sc.nextLine(); // limpiar salto pendiente

        System.out.print("Ingrese una frase completa: ");
        String frase = sc.nextLine();

        System.out.println("\nDatos ingresados");
        System.out.println("Entero: " + numero);
        System.out.println("Decimal: " + decimal);
        System.out.println("Palabra: " + palabra);
        System.out.println("Frase: " + frase);

        sc.close();
    }

    public static void manejarSaltoDeLineaPendiente() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();

        sc.nextLine(); // solución al problema

        System.out.print("Ingrese una frase completa: ");
        String texto = sc.nextLine();

        System.out.println("Número: " + numero);
        System.out.println("Texto: " + texto);

        sc.close();
    }
}