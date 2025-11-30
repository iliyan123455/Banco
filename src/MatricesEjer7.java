import java.util.Scanner;

public class MatricesEjer7 {
    public static void main(String[] args) {
        System.out.println("Matriz introducida: ");
        int[][] matriz = CrearMatriz();
        MostrarMatriz(matriz);

        int suma_Total = 0;
        int sumaDiagonal = 0;
        int valorMaximo = matriz[0][0];
        int valorMinimo = matriz[0][0];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                suma_Total += matriz[i][j];

                if (i == j) {
                    sumaDiagonal += matriz[i][j];
                }

                if (matriz[i][j] > valorMaximo) {
                    valorMaximo = matriz[i][j];
                }

                if (matriz[i][j] < valorMinimo) {
                    valorMinimo = matriz[i][j];
                }
            }
        }

        // Imprimir resultados fuera del bucle
        System.out.println(suma_Total);
        System.out.println( sumaDiagonal);
        System.out.println(valorMaximo);
        System.out.println(valorMinimo);
    }

    public static int[][] CrearMatriz() {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }
        return matriz;
    }

    public static void MostrarMatriz(int[][] matriz) {
        System.out.println("Mostrando matriz:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] );
            }
            System.out.println();
        }
    }
}
