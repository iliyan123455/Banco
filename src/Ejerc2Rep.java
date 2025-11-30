import java.util.Scanner;

public class Ejerc2Rep {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
double PrecioBase = 10.0;
double descuento = 0;
        System.out.println("Introdudce la edad: ");
int edad = scanner.nextInt();

if(edad < 18){
    descuento +=0.20;

} else if (edad > 60) {
    descuento +=0.30;

}
        System.out.println("tienes tarjeta de membrresia: s/n");
char tarjeta = scanner.next().toLowerCase().charAt(0);

if (tarjeta == 's'){
    descuento += 0.10;
}


double total = PrecioBase * descuento;
double precioFinal = PrecioBase - total;
        System.out.println("el precio base es: " + PrecioBase);
        System.out.println("el descuento aplicado es : " +total);
        System.out.println("precio final es: " + precioFinal);
    }
}
