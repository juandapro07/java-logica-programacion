package com.example;

public class ArreglosUnidimensionales {

    public static void declararCrearInicializar() {
        int[] arreglo1 = new int[3];
        arreglo1[0] = 10;
        
        int[] arreglo2 = {1, 2, 3, 4, 5};
    }

    public static void mostrarLongitud() {
        String[] nombres = {"Ana", "Luis", "Jose"};
        System.out.println(nombres.length);
    }

    public static void recorrerConForClasico() {
        int[] numeros = {10, 20, 30};
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
    }

    public static void recorrerConForEach() {
        int[] numeros = {10, 20, 30};
        for (int n : numeros) {
            System.out.println(n);
        }
    }

    public static void arrayComoParametroyRetorno() {
        int[] inicial = {1, 2, 3};
        recibirArray(inicial);
        int[] resultado = devolverArray();
    }

    private static void recibirArray(int[] arreglo) {
        System.out.println(arreglo.length);
    }

    private static int[] devolverArray() {
        return new int[]{100, 200};
    }
}