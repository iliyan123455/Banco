package Proyecto;

import java.util.SplittableRandom;

public class Perro {
    public enum Tipos{Pitubull, labrador, pastorAleman}

    private String nombre;
   private int edad;
   private String raza ;
Tipos tipos ;



   public  Perro(String nombre,  int edad , String raza, Tipos tipos){
        this.edad =edad; // nos referimos a la variable edad que esta dentro del objeto perro
        this.raza = raza;
        this.nombre = nombre;
        this.raza=raza;
        this.tipos=tipos;


    }


public String getNombre(){
       return nombre;
}
public void  setNombre(String nombre){
       this.nombre=nombre;
}


}
