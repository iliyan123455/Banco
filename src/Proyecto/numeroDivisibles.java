package Proyecto;

import java.util.Scanner;

public class numeroDivisibles {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        do {
            System.out.println("introduce un numero positivo: ");
            numero = scanner.nextInt();

            if (numero <= 0) {
                System.out.println("no se puede dividir introduce una operación valida");
            }


        } while (numero <= 0);


        for (int i = 0; i <= 10; i++) {

            System.out.println("la tabla de multiplicar  de:  " + i);

            for (int j = 0; j < 10; j++) {

                System.out.println("El numero es : " + i + "x " + j  + "=" + (i *j) );

            }
        }

    }

}




