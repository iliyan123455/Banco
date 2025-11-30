package ClasesObjetos;

import java.util.Scanner;

public class Clases {
    static void main() {

        var persona = new Person("iliyan" , 18 , 1.67, 68 , true);
        persona.SayHello();



        persona.nombre ="iliyan";
        System.out.println(persona.nombre);
    }
}
