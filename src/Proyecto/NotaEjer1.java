package Proyecto;

import java.util.Scanner;

public class NotaEjer1 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("introduce tu nota de 0 al 10");
        int nota = scanner.nextInt();

String resultado;
switch (nota){
    case 0, 1,2,3,4:

resultado = "Suspenso";
break;
    case 5, 6:
        resultado = "Aprobado";
        break;
    case 7,8:
        resultado = "notable";
        break;
    case 9,10:
        resultado = "sobresaliente";
        break;
    default:
        resultado = "nota no valida";
}

        System.out.println("calificacion : " + resultado);
    scanner.close();
    }
}
