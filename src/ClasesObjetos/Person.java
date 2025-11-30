package ClasesObjetos;

import java.io.OutputStream;
import java.util.Scanner;

public class Person {

    int edad;
    String nombre;
     private double altura;
    int peso;
    boolean VasAlGym;
public Person(String nombre, int edad,  double altura, int peso, boolean VasAlGym){
this.altura = altura;
    this.nombre = nombre;
    this.edad =  edad;
    this.peso = peso;
    this.VasAlGym = VasAlGym;

}



    public  void SayHello(){
        System.out.println("Hola yo soy  " + nombre + "  mi edad es " + edad + " añios , y mi altura es de: " + altura + "metros" +
                 "mi peso es de " + peso +  " kilos "  +  " y si voy al gym: "   + VasAlGym);

    }











}
