import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculadoraMatematica{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double numero;


        while (true) {
            try {
                System.out.print("Introduce un número: ");
                numero = sc.nextDouble();

                break;
            } catch (InputMismatchException e) {
                System.out.println("InputMismatchException: Introduzca un número válido");
                sc.nextLine();
            }
        }

        int opcion;


        do {
            System.out.println("\n========= MENÚ =========");
            System.out.println("1. Elevar el número a la potencia de 10");
            System.out.println("2. Calcular el valor absoluto");
            System.out.println("3. Calcular la raíz cuadrada");
            System.out.println("4. Calcular el exponencial )");
            System.out.println("5. Calcular área del círculo ");
            System.out.println("6. Redondear el número");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            try {


                opcion = sc.nextInt();
                sc.nextLine();
                switch (opcion) {
                    case 1:
                        System.out.println("Resultado: " + Math.pow(numero, 10));
                        break;

                    case 2:
                        System.out.println("Resultado: " + Math.abs(numero));
                        break;

                    case 3:
                        if (numero < 0) {
                            throw new ArithmeticException("No se puede calcular la raíz cuadrada de un número negativo");
                        }
                        System.out.println("Resultado: " + Math.sqrt(numero));
                        break;

                    case 4:
                        System.out.println("Resultado: " + Math.exp(numero));
                        break;

                    case 5:
                        System.out.println("Área: " + (Math.PI * Math.pow(numero, 2)));
                        break;

                    case 6:
                        System.out.println("Redondeado: " + Math.round(numero));
                        break;

                    case 7:
                        System.out.println("Saliendo...");
                        break;

                    default:

                        throw new IllegalArgumentException("Operación no válida. Intenta nuevamente");
                }

            } catch (InputMismatchException e) {
                System.out.println("InputMismatchException: Introduzca un número válido");
                sc.nextLine();
                opcion = 0;
            } catch (IllegalArgumentException e) {
                System.out.println("IllegalArgumentException: " + e.getMessage());
                opcion = 0;
            } catch (ArithmeticException e) {
                System.out.println("ArithmeticException: " + e.getMessage());
                opcion = 0;
            }

        } while (opcion != 7);

        sc.close();
    }
}
