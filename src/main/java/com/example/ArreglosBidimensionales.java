package com.example;

public class ArreglosBidimensionales {

    public static void declararCrearMatrices() {
        int[][] matriz1 = new int[2][2];
        matriz1[0][0] = 1;
        matriz1[0][1] = 2;
        matriz1[1][0] = 3;
        matriz1[1][1] = 4;

        int[][] matriz2 = {
            {5, 6},
            {7, 8}
        };
    }

    public static void recorrerMatriz() {
        int[][] matriz = {
            {10, 20},
            {30, 40}
        };

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void ejemploUsosTipicos() {
        int[][] tablaMultiplicar = new int[3][3];
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablaMultiplicar[i][j] = (i + 1) * (j + 1);
                System.out.print(tablaMultiplicar[i][j] + "\t");
            }
            System.out.println();
        }
    }
}