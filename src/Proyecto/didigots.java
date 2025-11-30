package Proyecto;

import java.util.Scanner;

public class didigots {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int numero;
        do {
            System.out.println("introduce un número:");
             numero = scanner.nextInt();

            if (numero < 0){
                System.out.println("ERROR, el numero debe ser positivo: ");
            }
        }while (numero < 0);

        for (int i = 1; i <= numero ; i++) {
            int triagular  = (i*(i+1))/2;
            System.out.printf("T(%d) = %d\n" ,i, triagular);

        }
        
        int numero1 =1;
        while (numero1 <= numero){
            int triagular1  = (numero1*(numero1+1))/2;
            System.out.println("T("+numero1 + ") = " + triagular1);
            numero1++;
        }
        
        
        
        
        

    }
}
