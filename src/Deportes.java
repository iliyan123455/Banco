import java.util.Scanner;

public class Deportes {

    enum Deporte {
        Natacion, Gimnasio, ArtesMarciales
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Deporte deporte = null;

        do {
            System.out.println("Selecciona un deporte:");
            System.out.println("1. Natacion");
            System.out.println("2. Gimnasio");
            System.out.println("3. ArtesMarciales");

            String opcion = scanner.next();

            if (opcion.equals("1")) {
                deporte = Deporte.Natacion;
                System.out.println("Practicas Natacion");
            } else if (opcion.equals("2")) {
                deporte = Deporte.Gimnasio;
                System.out.println("Practicas Gimnasio");
            } else if (opcion.equals("3")) {
                deporte = Deporte.ArtesMarciales;
                System.out.println("Tu deporte es Artes Marciales, el programa termina");
            } else {
                System.out.println("Opcion no valida");
            }

        } while (deporte != Deporte.ArtesMarciales);
    }
}
