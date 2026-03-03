package com.example;

public class VariablesYConstantes {
    public static void demostrarDeclaracionYAsignacion() {

        int edad = 18;
        double altura = 1.80;
        String nombre = "Juanda";

        System.out.println("Su edad es: " + edad);
        System.out.println("su altura es: " + altura);
        System.out.println("su nombre es    : " + nombre);
    }

    public static void demostrarConvencionesNombres() {

        int numeroEstudiantes = 25;
        String nombreCompleto = "Juan Daniel Paniagua";

        System.out.println(numeroEstudiantes);
        System.out.println(nombreCompleto);
    }

    public static void demostrarConstantes() {

        final double PI = 3.1416;

        System.out.println("Constante PI: " + PI);
    }

}
