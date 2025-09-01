package com.mycompany.busquedaarreglo;

public class BusquedaArreglo {

    public static void main(String[] args) {
         int[][] matriz = {
            {5, 6, 3},
            {8, 2, 4},
            {7, 1, 9}
        };

        int valorBuscado = 10;

        int[] pos = buscar(matriz, valorBuscado);

        if (pos[0] != -1) {
            System.out.println("Valor " + valorBuscado + " encontrado en [" + pos[0] + "," + pos[1] + "]");
        } else {
            System.out.println("Valor " + valorBuscado + " no encontrado.");
        }
    }

    static int[] buscar(int[][] matriz, int valor) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valor) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
