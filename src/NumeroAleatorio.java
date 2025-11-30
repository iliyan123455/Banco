
import java.util.Random;
import java.util.Scanner;

public class NumeroAleatorio {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    static int opcion;

    static void main() {

        do {
            Menu();
            switch (opcion) {

                case 1:
NumeroAleatorio();
break;
                case 2:
                    NumeroAlatorio1al20();
                    break;
                case 3:
                    Despedida();
                    break;
                default:
                    System.out.println("Operacion invalida");
break;
            }
        } while (opcion != 3);




    }
    public static void Menu(){

        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Jugar (Número del 1 al 10)");
        System.out.println("2. Jugar (Número del 1 al 20)");
        System.out.println("3. Salir");
        System.out.print("Elige una opción: ");
        opcion = scanner.nextInt();
    }
    public static void NumeroAleatorio() {
        int secreto = random.nextInt(10) + 1;
        int numero;
        int intentos = 0;
        System.out.println("adivina el numero de 1 al 10 ");
        do {
            System.out.println("introduce un numero: ");
            numero = scanner.nextInt();
            intentos++;
            if (numero != secreto) {

                System.out.println("Sigue intentandolo.");


            }


        } while (numero != secreto);
        System.out.println("lo has adivinado!!");

        System.out.println("el numero era: " + secreto + " y los intentos que has realizado son: " + intentos);
    }

    public static void NumeroAlatorio1al20() {
        int contador1 = 0;
        int secreto1= random.nextInt(20) + 1;
        int numero;
        System.out.println("EL NUMERO ES DE (1 AL 20)");
        do {

contador1++;

            System.out.println("introduce el nuevo numero aleatorio a generar: ");
            numero = scanner.nextInt();

if (secreto1 != numero) {
    System.out.println("sigue intentandolo: ");
}


        }while (numero !=secreto1);
        System.out.println("!!lo has adivinado ");
        System.out.println(". El numero era: " + secreto1 + " y el numero de intentos que has usado es de : "+ contador1);
    }

    public static void Despedida(){
        System.out.println("saliendo del programa...");
    }
}



