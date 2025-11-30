package Ejercicio3;

import SegundoTrimestre.Vehiculos;

public class Principal {
    static void main(String[] args) {

        CalcularArea [] Calculo = new CalcularArea[2];

        Cuadrado c = new Cuadrado();
        c.lado = 4;
        Circulo ci  = new Circulo();
ci.radio = 3;

Calculo[0] = c ;
Calculo[1] = ci;

        for (CalcularArea f : Calculo){
            System.out.println(f.calcularArea());

        }




    }
}
