package Proyecto;

import java.util.Scanner;

public class PedirNumero {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int suma = 0;
      int numero;
        do {
            System.out.println("introduce un numero : ");
            numero = scanner.nextInt();

            suma +=numero;

        }while (numero !=0);

        System.out.println(suma);
    }
}
