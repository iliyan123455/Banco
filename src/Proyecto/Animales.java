package Proyecto;

import java.util.Scanner;

public class Animales {
    static  int n;
    static void main() {
        Scanner scanner =new Scanner(System.in);

        Perro perros =  new Perro("iliyan", 12, "asda", Perro.Tipos.pastorAleman ); // esto seria la instancacion de la clase Perro y la llamamos con un new y modificamos los valores de ella

        perros.setNombre("nombre");
        System.out.println(perros.getNombre());
        //programacionn orientada a objetos
        /*
        * El pepe
        * sdas
        * sdad
        * sdad
        * asd
        * ad
        * ds
        *
        *
        *
        *
        *
        *
        *
        *
        *
        * */


        for(int i = 0; i <= n ; i++) {
            System.out.println("introduce un numero: ");
            n = scanner.nextInt();
            if (n <0 || n >10){
                System.out.println("introduce un numero entre 0 y 10");
            }

        }




    }
}
