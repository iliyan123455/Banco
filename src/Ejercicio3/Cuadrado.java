package Ejercicio3;

public class Cuadrado extends  CalcularArea{
public double lado;

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}
