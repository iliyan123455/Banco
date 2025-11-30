package Proyecto;

import java.util.Scanner;

public class Nuevo {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("introduce un numero: ");
        int numero = scanner.nextInt();
        int digito;
        if (numero ==0){
            digito =1;
        }else {
            digito= String.valueOf(numero).length();
        }
        System.out.println("el numero tiene" + digito);

    }
}
