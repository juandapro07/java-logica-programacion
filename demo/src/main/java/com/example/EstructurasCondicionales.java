package com.example;

public class EstructurasCondicionales {

    public static void ejemploIf() {

        int edad = 20;

        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        }
    }

    public static void ejemploIfElse() {

        int edad = 16;

        if (edad >= 18) {
            System.out.println("Mayor de edad");
        } else {
            System.out.println("Menor de edad");
        }
    }

    public static void ejemploIfElseIf() {

        int nota = 3;

        if (nota >= 4) {
            System.out.println("Excelente");
        } else if (nota >= 3) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }


    public static void ejemploSwitch() {

        int dia = 2;

        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            default:
                System.out.println("Otro día");
        }
    }
}