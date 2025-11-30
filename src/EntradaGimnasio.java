import java.util.Scanner;

public class EntradaGimnasio {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double Entrada = 10.0;
        double descuento  =0.0;
        System.out.println("Eres nuevo?? (S /N)  ");
        char neuvo = scanner.next().charAt(0);

        if (neuvo== 'S'){
            descuento +=0.20;
        }else {
            descuento +=0.10;
        }

        double precioFinal = Entrada * descuento;


        System.out.println("el preccio final es: " + precioFinal);









    }
}
