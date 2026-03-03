package com.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ManejoBasicoExcepciones {

    public static void ejemploTryCatchDivision() {
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero.");
        }
    }

    public static void ejemploTryCatchInput() {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Ingresa un número entero: ");
            int numero = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error: El dato ingresado no es un número válido.");
        }
    }

    public static void ejemploBloqueFinally() {
        try {
            System.out.println("Ejecutando proceso...");
        } catch (Exception e) {
            System.out.println("Ocurrió un error.");
        } finally {
            System.out.println("Este bloque siempre se ejecuta, haya error o no.");
        }
    }

    public static void evitarCierrePrograma() {
        boolean datoValido = false;
        Scanner scanner = new Scanner(System.in);
        
        while (!datoValido) {
            try {
                System.out.print("Intenta ingresar un número para continuar: ");
                int n = scanner.nextInt();
                datoValido = true;
                System.out.println("Programa continuó exitosamente.");
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Reintentando...");
                scanner.nextLine();
            }
        }
    }
}