package com.example;

public class TiposDeDatosPrimitivos {
 public static void demostrarEnteros() {

        byte b = 16; //almacena valores entre -128 y 127
        short s = 10205; //almacena valores entre -32,768 y 32,767
        int i = 50000; //almacena valores entre -2^31 y 2^31-1
        long l = 100340L; //almacena valores entre -2^63 y 2^63-1, se recomienda usar para números enteros grandes

        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
    }

    public static void demostrarFlotantes() {

        float f = 4.3f;
        double d = 9.88;

        System.out.println(f);
        System.out.println(d);
    }

    public static void demostrarCaracter() {

        char letra = 'J';
        System.out.println(letra);
    }

    public static void demostrarBooleano() {

        boolean activo = true;
        System.out.println(activo);
    }

}
