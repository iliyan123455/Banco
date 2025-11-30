package Proyecto;

import java.util.Scanner;

public class Usuario {

    static String nombre = "Anonimo";
    static int contrasenia = 1234;
    static Scanner scanner = new Scanner(System.in);

    static void main(String[] args) {
        int opcion;
        do {
            Menu();
            System.out.println("Selecciona las opciones a selecionar: ");
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    crearUsuario();
                    break;
                case 2:
                    EntrarPerfil();
                    break;
                case 3:
                    Salir();
                    break;
                default:
                    System.out.println("operacion invalida, introduce un numero valido");
            }


        } while (opcion != 3);


    }

    public static void Menu() {
        System.out.println("====MENU======");
        System.out.println("1. Crear Usuario");
        System.out.println("2. Entrar perfil");
        System.out.println("3. Salir");
    }

    public static void crearUsuario() {

        System.out.println("introduce tu nombre ");
        nombre = scanner.next();
        System.out.println("introduce tu contrasenia ");
        contrasenia = scanner.nextInt();

        System.out.println("configuraacion echa correctamente ");

    }

    public static void EntrarPerfil() {
        int intentos = 3;
        int pinintroducido;
        boolean AccesoCOrrecto = false;
        while (intentos > 0 && !AccesoCOrrecto) {
            System.out.println("BIENVENIDO " + nombre + " introduce tu contraseña de acceso ");
            pinintroducido = scanner.nextInt();

            if (pinintroducido == contrasenia) {
                System.out.println("tu contraseña es correcta ");
                AccesoCOrrecto = true;
            } else {
                intentos--;
            }
            if (intentos > 0) {
                System.out.println("Contraseña incorrecta, intentos restantes" + intentos);
            }

        }
        if (!AccesoCOrrecto){
            System.out.println("cuenta bloqueada");
        }
    }
public static void Salir(){
    System.out.println("saliendo del programa");
}
}