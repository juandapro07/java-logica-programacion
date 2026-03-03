package com.example;

public class ConversionDeTipos {
     public static void demostrarCastingImplicito() {

        int numero = 77;
        double resultado = numero;

        System.out.println(resultado);
    }

    public static void demostrarCastingExplicito() {

        double numero = 7.3;
        int resultado = (int) numero;

        System.out.println(resultado);
    }

    public static void demostrarPerdidaPrecision() {

        double numero = 9.99;
        int resultado = (int) numero;

        System.out.println("Valor original: " + numero);
        System.out.println("Valor convertido: " + resultado);
    }

}
