package Practica2.src.mx.edu.tesoem.isc.informacion;

public class Datos {
    private String nombre;
    private int edad;
    private String correo;

    //contructor
    public Datos (String nombre, int edad, String correo){
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;

    }
//constructor para inicializar
    public Datos (){}


    //gets
    public String getNombre (){
        return nombre;
    }

    
    public int getEdad (){
        return edad;
    }
    
    
    public String getCorreo (){
        return correo;
    }
//sets
    public void setNombre (String nombre){
        this.nombre = nombre;
    }

    public void setEdad(int edad){
        this.edad = edad;
    }

    public void setCorreo (String correo){
        this.correo = correo;
    }

//





}
