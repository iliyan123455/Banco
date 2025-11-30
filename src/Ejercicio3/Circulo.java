package Ejercicio3;

public class Circulo extends  CalcularArea{
    double radio;

    @Override
    public double calcularArea() {
        return  Math.PI * radio * radio;
    }

}
