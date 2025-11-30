package SegundoTrimestre;
import java.util.Scanner;

public class MatricesCruz2 {
    static Scanner scanner = new Scanner(System.in);
    static void main() {
int numero;
        do {
    System.out.println("INTTRODUCE EL NUMERO DE FILAS Y COLUMNAS : ");
    numero = scanner.nextInt();
    if (numero <=0 || numero %2 ==0){
        System.out.println("Error el numero debe ser positivo o impar ");
    }

}while (numero <= 0 || numero % 2 ==0);


int [][] CrearMatri = CrearMatriz(numero);
MostrarMatriz(CrearMatri);


    }
    public static int [][] CrearMatriz(int n){
int[][] matriz = new int[n][n];
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <n ; j++) {
                if (i ==j || i + j == n-1){
                    matriz[i][j] = 1;

                }else {
                    matriz[i][j] = 0;
                }
            }

        }
        return matriz;
    }
    public static void MostrarMatriz(int[][] matriz){
        for (int i = 0; i <matriz.length ; i++) {
            for (int j = 0; j <matriz.length ; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }
    }
}
