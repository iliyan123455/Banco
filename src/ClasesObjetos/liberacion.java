package ClasesObjetos;
public class liberacion {

    static class Objeto {
        String nombre;

        Objeto(String nombre) {
            this.nombre = nombre;
            System.out.println("Objeto creado: " + nombre);
        }
    }

    public static void main(String[] args) {

        Objeto obj = new Objeto("A");

        // 2. Perder la referencia (el objeto queda listo para el Garbage Collector)
        obj = null;


        System.out.println("Solicitando Garbage Collector...");
        System.gc();

        // 4. Liberar un recurso externo usando try-with-resources
        try (java.io.FileInputStream f = new java.io.FileInputStream("archivo.txt")) {
            System.out.println("Archivo abierto.");
        } catch (Exception e) {
            System.out.println("No se pudo abrir el archivo.");
        }

        System.out.println("Fin del programa.");
    }
}
