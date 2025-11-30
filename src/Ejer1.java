import java.util.Scanner;

public class Ejer1 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        int numero;
        do {
            System.out.println("introduce un numero poositivo: ");
            numero = scanner.nextInt();
            if (numero < 0) {
                System.out.println("el numero es negativo. Introducelo otravez. ");


            } else {
                System.out.println("el numero es positivo");
            }

        }while (numero < 0 );



        int numero1 = 1;
        do {
            int tringular = (numero1*(numero1 +1))/2;
            System.out.println("T ("  + numero1  + ") = " +  tringular);
            numero1++;

        }while (numero1 <= numero);












    }


}
