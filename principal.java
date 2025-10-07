package Practica2.src.mx.edu.tesoem.isc.principal;

import Practica2.src.mx.edu.tesoem.isc.informacion.Datos;

public class principal {

    public static void main (String [] args){
        Datos objdatos = new Datos ( "Adrian", 19, "Adriangmh20@gmail.com");
        System.out.println("Nombre " + objdatos.getNombre());
        System.out.println("Edad "+ objdatos.getEdad());
        System.out.println("Correo " + objdatos.getCorreo());

        Datos objedatos2 = new Datos();
        objedatos2.setNombre(" Juan Perez");
        objedatos2.setEdad(30);
        objedatos2.setCorreo(" Juanperez@tesoem.edu.mx");
        System.out.println("Nombre " + objedatos2.getNombre());
        System.out.println("Edad " + objedatos2.getEdad());
        System.out.println("Correo " + objedatos2.getCorreo() );

    }
    
}
