package com.example;

public class MetodosEstaticosSimples {

 
    public static void ejemploDeclaracionLlamada() {
        System.out.println("--- Declaración y Llamada ---");
        saludar(); 
    }

    private static void saludar() {
        System.out.println("Hola, este es un método estático simple.");
    }

 
    public static void ejemploPasoParametros() {
        System.out.println("--- Paso de Parámetros ---");
        mostrarSuma(5, 10);
    }

    private static void mostrarSuma(int a, int b) {
        int resultado = a + b;
        System.out.println("La suma de " + a + " + " + b + " es: " + resultado);
    }

   
    public static void ejemploRetornoValores() {
        System.out.println("--- Retorno de Valores ---");
        double area = calcularAreaCirculo(5.0);
        System.out.println("El área del círculo es: " + area);
    }

    private static double calcularAreaCirculo(double radio) {
        return Math.PI * Math.pow(radio, 2); 
    }


    public static void ejemploSobrecarga() {
        System.out.println("--- Sobrecarga de Métodos ---");
        imprimirDato("Texto");  
        imprimirDato(100);        
    }

    private static void imprimirDato(String texto) {
        System.out.println("Imprimiendo String: " + texto);
    }

    private static void imprimirDato(int numero) {
        System.out.println("Imprimiendo entero: " + numero);
    }
}