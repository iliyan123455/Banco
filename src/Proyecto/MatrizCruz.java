package Proyecto;

import java.util.Scanner;

public class MatrizCruz {
    static Scanner scanner = new Scanner(System.in);
    static void main(String[] args) {
        int n;
        do {


            System.out.println("introduce el numero de filas : ");
            n = scanner.nextInt();

            if (n <= 0|| n %2 ==0 ){
                System.out.println("ERROR: introduce un numero valido");

            }

        } while (n <= 0 || n %2 ==0 );
        int [][]matriz = CrearMatriz(n);
        mostrarMatriz(matriz);
        int [][] matriz1 = CrearMatriz(n);
        int [][] matriz2 = CrearMatriz(n);

        mostrarMatriz(matriz1);
        mostrarMatriz(matriz2);

        int [][] suma =  SumarMatrices(matriz1 , matriz2);
        System.out.println("la suma es : ");
        mostrarMatriz(suma);
    }


    public static int[][] CrearMatriz(int n ) {
        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j || i +j == n -1) { //matriz en cruz
                    matriz[i][j] = 1;
                } else {
                    matriz[i][j] = 0;
                }
            }
        }

        return matriz; // devuelve la matriz
    }


    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static  int [][] SumarMatrices(int[][] m1 , int[][] m2){
        int [][] suma = new int[m2.length][m2[0].length];
        for (int i = 0; i <m2.length ; i++) {
            for (int j = 0; j <m2[i].length ; j++) {
                suma[i][j] = m1[i][j] + m2[i][j];


            }

        }
        return suma;
    }
}

