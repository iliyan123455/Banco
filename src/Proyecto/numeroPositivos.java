package Proyecto;

import java.util.Scanner;

public class numeroPositivos {
    static void main() {
        Scanner scanner =  new Scanner(System.in);
        int postivo= 0;
        int negativo = 0;
        int ceros= 0;
        int [] numeros = new int[10];


        for (int i = 0; i <numeros.length ; i++) {

            System.out.println("numero " +(i +1) + ": ");
        numeros[i] = scanner.nextInt();
        }

        for (int i = 0; i <numeros.length ; i++) {
            if (numeros[i] > 0){
                postivo++;
            } else if (numeros[i] <0) {
                negativo++;

            }
            else {
                ceros++;
            }
        }


        System.out.println("Los numeros positivos son: " + postivo);
        System.out.println("los negativos son: "  + negativo);
        System.out.println("los ceros que tiene son : " + ceros);
    }
}
