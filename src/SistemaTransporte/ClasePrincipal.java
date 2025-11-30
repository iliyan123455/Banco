package SistemaTransporte;

public class ClasePrincipal {
    static void main(String[] args) {

        Transporte [] trans = new Transporte[3];

        Coche car = new Coche();
        Barco boat = new Barco();
        Avion plane = new Avion();
trans[0] = car; // definimos el objeto creado de la array
trans[1] = boat;
trans[2] = plane;



        for (Transporte tr : trans){
            tr.Moverse();
        }

// el coche no se  mueve, hace un moviemiento generico


    }


}
