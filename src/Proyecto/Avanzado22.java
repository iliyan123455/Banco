package Proyecto;

import javax.swing.*;
import java.util.Scanner;

public class Avanzado22 {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int edad;
        double decuento = 0;

        System.out.println("introduce tu edad: ");
        edad = scanner.nextInt();

        if (edad == 18){
            System.out.println("ACESSO permitido, puedes acceder a la discoteca");
            decuento += 0.20;
        }

        if (edad < 18 ){
            System.out.println("tu no  puedes acceder, debes ser mayor de edad ");
        }else {
            System.out.println("Acceso Permitido");
        }

       if (edad > 30 ){
           System.out.println("eres mayor de 30 anios");
           decuento +=0.10;
       }

        System.out.println("el descuento total es" + (decuento * 100) + " %") ;






    }
}
