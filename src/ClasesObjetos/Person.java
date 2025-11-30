package ClasesObjetos;

import java.io.OutputStream;
import java.util.Scanner;

public class Person {

    int edad;
    String nombre;
     private double altura;
    double  peso;
    boolean VasAlGym;
public Person(String nombre, int edad,  double altura, double  peso, boolean VasAlGym){
this.altura = altura;
    this.nombre = nombre;
    this.edad =  edad;
    this.peso = peso;
    this.VasAlGym = VasAlGym;
if (!VasAlGym ){
    System.out.println("Entrada denegada: ");
     boolean b = false;

}else {
    System.out.println("Entrada permitida");

boolean b = true;
}




}



    public  void SayHello(){
        System.out.println("Hola yo soy  " + nombre + "  mi edad es: " + edad + " añios , y mi altura es de: " + altura + "metros" +
                 "mi peso es de " + peso +  " kilos "  +  " y si voy al gym: "   + VasAlGym);

    }











}
