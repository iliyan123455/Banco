import java.util.ArrayList;
import java.util.Scanner;

public class SumarArray {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        int [] numero = {1,400,200,10,220};
        int [] numero2 = {1,200,500,222,102};

int [] resultado = SumarArra(numero, numero2);
for (int r : resultado){
    System.out.println(r);
}

    }
    public static int [] SumarArra(int [] numero, int[] numero2 ){

int[] resultado = new int[numero.length];
        for (int i = 0; i <resultado.length ; i++) {
          resultado[i] = numero[i] + numero2[i];
        }
        System.out.println(", ");
        return resultado;
    }

}
