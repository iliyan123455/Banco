package Cuentas;

public class Main {

/* este es mi primer comentario para github */
/* mi segundo comentario */
    public static void main(String[] args) {
        Cuenta CuentaIliyan;
        CuentaIliyan = new Cuenta("Antonio López", "1000-2365-85-1230456789", 2500);
        System.out.println(CuentaIliyan.toString());
        System.out.println("\nEl saldo actual es: "+ CuentaIliyan);
        try {
            System.out.println("Retiramos " + (double) 2000 + " en cuenta");
            CuentaIliyan.retirar((double) 2000);
        } catch (Exception e1) {
                System.out.println("Error: " + e1.getMessage());
            }


        try {
            int i = 2000;
            System.out.println("Retiramos " + i + " en cuenta");
            CuentaIliyan.retirar(i);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }
        try {
            int B = 600;
            System.out.println("Ingresamos " + B + " en cuenta");
            CuentaIliyan.ingresar(B);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }

        System.out.println("El saldo actual es: "+ CuentaIliyan);
    }
}