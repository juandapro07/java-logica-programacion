package com.example;

public class Operadores {

    public static void demostrarAritmeticos() {
        int a = 10;
        int b = 3;

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (a / b));
        System.out.println("Módulo: " + (a % b));
    }

    public static void demostrarIncrementoDecremento() {
        int x = 5;

        System.out.println("Prefijo ++x: " + (++x));
        System.out.println("Sufijo x++: " + (x++));
        System.out.println("Valor final de x: " + x);
    }

    public static void demostrarRelacionales() {
        int a = 10;
        int b = 5;

        System.out.println(a > b);
        System.out.println(a >= b);
        System.out.println(a < b);
        System.out.println(a <= b);
        System.out.println(a == b);
        System.out.println(a != b);
    }

    public static void demostrarLogicos() {
        boolean x = true;
        boolean y = false;

        System.out.println(x && y);
        System.out.println(x || y);
        System.out.println(!x);
    }

    public static void demostrarAsignacionCompuesta() {
        int n = 10;

        n += 5;
        System.out.println("+= : " + n);

        n -= 3;
        System.out.println("-= : " + n);

        n *= 2;
        System.out.println("*= : " + n);

        n /= 4;
        System.out.println("/= : " + n);

        n %= 3;
        System.out.println("%= : " + n);
    }

    public static void demostrarOperadorTernario() {
        int edad = 18;

        String resultado = (edad >= 18) ? "Mayor de edad" : "Menor de edad";
        System.out.println(resultado);
    }
}
