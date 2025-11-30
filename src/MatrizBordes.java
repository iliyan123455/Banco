import java.util.Scanner;

public class MatrizBordes {
    static Scanner scanner =  new Scanner(System.in);
    static void main() {


        System.out.println("intorduce la matriz A");
        int  [] [] matriz1 = CrearMatriz();
        System.out.println("introduce la matriz B ");
        int  [] [] matriz2 = CrearMatriz();
int [][] matrizResultante = Suma(matriz1,matriz2);
        System.out.println("la matriz suma es: ");
MostrarMatriz(matrizResultante);
MostrarMatriz(matriz1);
MostrarMatriz(matriz2);
    }
    public static int[][] CrearMatriz(){
        
        int [] [] CatrizCreada  =new  int[3][3];
        for (int i = 1; i < 3; i++) {
            for (int j = 1; j < 3; j++) {
                System.out.printf("introduce el valor de la matriz para la posicion %d,%d: " , i , j);
                CatrizCreada[i][j] = scanner.nextInt();



            }

            
        }




        return CatrizCreada;
    }

public static int [][] Suma (int [][] matriz1, int [][] matriz2){
int [] [] suma = new int[3][3];


    for (int i = 1; i <3 ; i++) {
        for (int j = 1; j < 3; j++) {
 suma[i][j] = matriz1[i][j] + matriz2[i][j];

        }

    }

return suma;
}
public static void  MostrarMatriz(int [] [] matriz ) {

    for (int i = 1; i <3 ; i++) {
        for (int j = 1; j < 3; j++) {
            System.out.printf("%d" , matriz[i][j]);
        }
        System.out.println("");
    }
    System.out.println("");


}
}


